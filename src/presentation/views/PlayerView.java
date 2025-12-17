package presentation.views;

import javafx.scene.control.Button;
import javafx.scene.layout.*;
import presentation.ui.*;

public class PlayerView extends BorderPane {

    private final ControlUI controlUI;
    private final LabelUI labelUI;
    private final CoverUI coverUI;
    private final TimeUI timeUI;
    private final Button openPlaylistButton;
    private final Button addSongButton;
    private final VolumeUI volumeUI;

    public PlayerView() {

        controlUI = new ControlUI();
        labelUI = new LabelUI();
        coverUI = new CoverUI();
        timeUI = new TimeUI();
        volumeUI = new VolumeUI();

        openPlaylistButton = new Button();
        openPlaylistButton.setId("open-playlist-button");
        openPlaylistButton.getStyleClass().add("icon-button");

        addSongButton = new Button();
        addSongButton.setId("open-tracklist-button");
        addSongButton.getStyleClass().add("icon-button");

        HBox topBar = new HBox();
        topBar.setId("top-bar");

        Region spacerLeft = new Region();
        Region spacerRight = new Region();

        HBox.setHgrow(spacerLeft, Priority.ALWAYS);
        HBox.setHgrow(labelUI, Priority.ALWAYS);
        HBox.setHgrow(spacerRight, Priority.ALWAYS);

        topBar.getChildren().addAll(
                addSongButton,
                spacerLeft,
                labelUI,
                spacerRight,
                openPlaylistButton
        );

        //CENTER
        VBox centerBox = new VBox(15, coverUI, timeUI);
        centerBox.setId("center-box");
        VBox.setVgrow(centerBox, Priority.ALWAYS);


        //BOTTOM
        HBox bottomBox = new HBox();
        bottomBox.setId("bottom-box");

        bottomBox.getChildren().addAll(
                controlUI,
                volumeUI.getVolumeButton() 
        );

        bottomBox.setSpacing(15);

        setTop(topBar);
        setCenter(centerBox);
        setBottom(bottomBox);

        setId("player-view");
    }

    //getters

    public ControlUI getControlView() {
        return controlUI;
    }

    public LabelUI getLabelUI() {
        return labelUI;
    }

    public CoverUI getCoverUI() {
        return coverUI;
    }

    public TimeUI getTimeUI() {
        return timeUI;
    }

    public Button getOpenPlaylistButton() {
        return openPlaylistButton;
    }

    public Button getAddSongButton() {
        return addSongButton;
    }

    public VolumeUI getVolumeUI() {
        return volumeUI;
    }
}
