package presentation.controllers;

import business.MP3Player;
import business.Playlist;
import business.Track;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import presentation.PlaylistContext;
import presentation.ViewContainer;
import presentation.views.PlayerView;
import presentation.views.PlaylistView;
import presentation.views.PlaylistChooserDialog;

public class PlayerViewController {

    private final PlayerView view;
    private final MP3Player player;
    private final ViewContainer container;
    private final PlaylistView playlistView;
    private final PlaylistContext context;

    public PlayerViewController(
            PlayerView view,
            MP3Player player,
            ViewContainer container,
            PlaylistView playlistView,
            PlaylistContext context
    ) {
        this.view = view;
        this.player = player;
        this.container = container;
        this.playlistView = playlistView;
        this.context = context;

        initialize();
    }

    private void initialize() {

        // volume
        view.getVolumeUI().bindVolume(player.volumeProperty());

        var control = view.getControlView();

        // play, pause
        control.getPlayButton().setOnAction(e -> new Thread(() -> {
            if (player.isPlaying()) {
                player.pause();
            } else {
                player.play();
            }
        }).start());

        // Controls
        control.getNextButton().setOnAction(e -> player.skip());
        control.getBackButton().setOnAction(e -> player.skipBack());
        control.getRepeatButton().setOnAction(e -> player.toggleRepeat());
        control.getSchuffleButton().setOnAction(e -> player.toggleShuffle());

        control.bindRepeat(player.repeatProperty());
        control.bindShuffle(player.shuffleProperty());

        view.getOpenPlaylistButton().setOnAction(e -> container.show(playlistView));

        // track wechseln
        player.currentTrackProperty().addListener((obs, oldT, newT) -> {
            if (newT != null) {
                Platform.runLater(() -> {
                    updateTrackUI();
                    playlistView.getTrackView().getTrackList()
                            .getSelectionModel().select(newT);
                    playlistView.getTrackView().getTrackList().scrollTo(newT);
                    control.setPlayState(player.isPlaying());
                });
            }
        });

        // SYNC PLAY BUTTONS WITH PlaylistView
        player.playingProperty().addListener((obs, wasPlaying, isPlaying) -> {
            Platform.runLater(() -> {
                control.setPlayState(isPlaying);
                playlistView.getControlUI().setPlayState(isPlaying);
            });
        });

        // zeit
        view.getTimeUI().getProgressBar().valueProperty()
                .bind(player.currentTimeProperty());
        view.getTimeUI().getProgressBar().maxProperty()
                .bind(player.totalTimeProperty());

        player.currentTimeProperty().addListener((obs, o, n) ->
                Platform.runLater(() -> view.getTimeUI().setCurrentTime(format(n.intValue()))));
        player.totalTimeProperty().addListener((obs, o, n) ->
                Platform.runLater(() -> view.getTimeUI().setTotalTime(format(n.intValue()))));

        view.getAddSongButton().setOnAction(e -> onAddSongButtonClicked());
    }

    //song hinzufügen
    private void onAddSongButtonClicked() {
        Track track = player.getCurrentTrack();
        if (track == null) {
            showAlert("Kein Song ausgewählt");
            return;
        }

        PlaylistChooserDialog dialog = new PlaylistChooserDialog(context.getPlaylists());
        var result = dialog.showAndWait();
        if (result.isEmpty()) return;

        String playlistName = result.get();
        Playlist playlist = context.getPlaylists().stream()
                .filter(p -> p.getName().equals(playlistName))
                .findFirst()
                .orElse(null);

        try {
            if (playlist == null) {
                playlist = context.createPlaylistWithTracks(
                        playlistName,
                        java.util.List.of(track)
                );
            } else if (!playlist.getTracks().contains(track)) {
                playlist.addTrack(track);
            }
            showInfo("Zum Playlist \"" + playlist.getName() + "\" hinzugefügt");
        } catch (Exception e) {
            showAlert("Fehler beim Erstellen der Playlist");
            e.printStackTrace();
        }
    }

    private void updateTrackUI() {
        Track t = player.getCurrentTrack();
        if (t == null) return;
        view.getLabelUI().setSongTitle(t.getTitle());
        view.getLabelUI().setPerformerName(t.getArtist());
        view.getCoverUI().setCover(t.getAlbumCoverData());
    }

    private void showAlert(String msg) {
        Alert a = new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }

    private void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }

    private String format(int sec) {
        return String.format("%d:%02d", sec / 60, sec % 60);
    }
}
