package presentation.views;

import business.Playlist;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.*;
import presentation.ui.ControlUI;
import presentation.ui.VolumeUI;

public class PlaylistView extends BorderPane {

    private final ComboBox<Playlist> playlistSelector;
    private final Button backButton;
    private final TrackView trackView;

    private final ControlUI controlUI;
    private final VolumeUI volumeUI;

    public PlaylistView() {

        controlUI = new ControlUI();
        volumeUI = new VolumeUI();

        playlistSelector = new ComboBox<>();

        backButton = new Button();
        backButton.setId("back-button2");
        backButton.getStyleClass().add("icon-button");

        trackView = new TrackView();

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox topBar = new HBox(
                backButton,
                spacer,
                playlistSelector
        );

        topBar.setAlignment(Pos.CENTER);
        topBar.setSpacing(15);
        topBar.setId("playlist-top-bar");

        HBox bottomBar = new HBox();
        bottomBar.setSpacing(15);
        bottomBar.setAlignment(Pos.CENTER_LEFT);

        Region leftSpacer = new Region();
        Region rightSpacer = new Region();

        HBox.setHgrow(leftSpacer, Priority.ALWAYS);
        HBox.setHgrow(rightSpacer, Priority.SOMETIMES);

        bottomBar.getChildren().addAll(
         leftSpacer,
         controlUI,
         rightSpacer,
         volumeUI.getVolumeButton()
        );
        bottomBar.setId("playlist-bottom-bar");

        setTop(topBar);
        setCenter(trackView);
        setBottom(bottomBar);

        setId("playlist-view");
    }

    //getters
    public ComboBox<Playlist> getPlaylistSelector() {
        return playlistSelector;
    }

    public Button getBackButton() {
        return backButton;
    }

    public TrackView getTrackView() {
        return trackView;
    }

    public ControlUI getControlUI() {
        return controlUI;
    }

    public VolumeUI getVolumeUI() {
        return volumeUI;
    }
}
