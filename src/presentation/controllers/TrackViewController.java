package presentation.controllers;

import business.MP3Player;
import business.Playlist;
import business.Track;
import javafx.scene.input.MouseButton;
import presentation.views.TrackView;

public class TrackViewController {
    private final TrackView view;
    private final MP3Player player;

    public TrackViewController(TrackView view, MP3Player player) {
        this.view = view;
        this.player = player;

        initialize();
    }

    private void initialize() {

        view.getTrackList().setOnMouseClicked(event -> {

            if (event.getButton() == MouseButton.PRIMARY &&
                event.getClickCount() == 2) {

                Track selectedTrack =
                    view.getTrackList()
                        .getSelectionModel()
                        .getSelectedItem();

                if (selectedTrack != null) {
                    playSelectedTrack(selectedTrack);
                }
            }
        });
    }

    private void playSelectedTrack(Track track) {
        Playlist playlist = player.getPlaylist();
        if (playlist != null) {
            playlist.setCurrent(track);
            player.play();
        }
    }
}
