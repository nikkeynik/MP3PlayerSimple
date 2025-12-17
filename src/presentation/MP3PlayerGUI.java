package presentation;

import business.MP3Player;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import presentation.controllers.*;
import presentation.views.PlayerView;
import presentation.views.PlaylistView;

public class MP3PlayerGUI extends Application {

    private MP3Player player;

    @Override
    public void start(Stage stage) {

        player = new MP3Player();

        ViewContainer container = new ViewContainer();

        PlaylistContext playlistContext = new PlaylistContext();

        PlayerView playerView = new PlayerView();
        PlaylistView playlistView = new PlaylistView();

        new PlayerViewController(
                playerView,
                player,
                container,
                playlistView,
                playlistContext
        );

        new PlaylistViewController(
                playlistView,
                player,
                container,
                playerView,
                playlistContext
        );

        new TrackViewController(
                playlistView.getTrackView(),
                player
        );

        container.show(playerView);

        Scene scene = new Scene(container, 500, 600);
        scene.getStylesheets()
                .add(getClass().getResource("style.css").toExternalForm());

        stage.setScene(scene);
        stage.setTitle("MP3 Player");
        stage.show();
    }

    @Override
    public void stop() {
        if (player != null) {
            player.stop();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
