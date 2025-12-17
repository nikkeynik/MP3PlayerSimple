package presentation.controllers;

import business.MP3Player;
import business.Track;
import javafx.application.Platform;
import javafx.scene.input.MouseButton;
import presentation.PlaylistContext;
import presentation.ViewContainer;
import presentation.views.PlayerView;
import presentation.views.PlaylistView;

public class PlaylistViewController {

    private final PlaylistView view;
    private final MP3Player player;
    private final ViewContainer container;
    private final PlayerView playerView;
    private final PlaylistContext context;

    public PlaylistViewController(
            PlaylistView view,
            MP3Player player,
            ViewContainer container,
            PlayerView playerView,
            PlaylistContext context
    ) {
        this.view = view;
        this.player = player;
        this.container = container;
        this.playerView = playerView;
        this.context = context;

        initialize();
    }

    private void initialize() {

        // volume
        view.getVolumeUI().bindVolume(player.volumeProperty());

        var control = view.getControlUI();

        // play, pause
        control.getPlayButton().setOnAction(e -> new Thread(() -> {
            if (player.isPlaying()) {
                player.pause();
            } else {
                player.play();
            }
        }).start());

        // control buttons
        control.getNextButton().setOnAction(e -> player.skip());
        control.getBackButton().setOnAction(e -> player.skipBack());
        control.getRepeatButton().setOnAction(e -> player.toggleRepeat());
        control.getSchuffleButton().setOnAction(e -> player.toggleShuffle());

        control.bindRepeat(player.repeatProperty());
        control.bindShuffle(player.shuffleProperty());

        // sync play buttons with play view
        player.playingProperty().addListener((obs, wasPlaying, isPlaying) -> {
            Platform.runLater(() -> {
                // PlaylistView Play/Pause
                control.setPlayState(isPlaying);
                // PlayerView Play/Pause
                playerView.getControlView().setPlayState(isPlaying);
            });
        });

        view.getPlaylistSelector().setItems(context.getPlaylists()); //playlist selector

        context.getPlaylists().stream()
                .filter(p -> "Default".equals(p.getName()))
                .findFirst()
                .ifPresent(p -> {
                    view.getPlaylistSelector().setValue(p);
                    player.setPlaylist(p);
                    view.getTrackView().getTrackList().setItems(
                            javafx.collections.FXCollections.observableArrayList(p.getTracks())
                    );
                });

        view.getBackButton().setOnAction(e -> container.show(playerView));

        view.getPlaylistSelector().valueProperty().addListener((obs, o, n) -> {
            if (n != null) {
                player.setPlaylist(n);
                view.getTrackView().getTrackList().setItems(
                        javafx.collections.FXCollections.observableArrayList(n.getTracks())
                );
            }
        });

        // double click
        view.getTrackView().getTrackList().setOnMouseClicked(e -> {
            if (e.getButton() == MouseButton.PRIMARY && e.getClickCount() == 2) {
                Track track = view.getTrackView().getTrackList()
                        .getSelectionModel()
                        .getSelectedItem();
                if (track != null) {
                    new Thread(() -> {
                        player.getPlaylist().setCurrent(track);
                        player.play();
                    }).start();
                }
            }
        });

        // change current track
        player.currentTrackProperty().addListener((obs, oldT, newT) -> {
            if (newT != null) {
                Platform.runLater(() -> {
                    view.getTrackView().getTrackList()
                            .getSelectionModel().select(newT);
                    view.getTrackView().getTrackList().scrollTo(newT);
                });
            }
        });
    }
}
