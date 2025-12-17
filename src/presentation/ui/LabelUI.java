package presentation.ui;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class LabelUI extends VBox {

    private Label songTitle;
    private Label performerName;

    public LabelUI() {
        songTitle = new Label("Title");
        songTitle.getStyleClass().add("song-title");
        performerName = new Label("Artist");
        performerName.getStyleClass().add("performer-name");
        this.getChildren().addAll(songTitle, performerName);
        setSpacing(5);

        this.getStyleClass().add("label-ui");
    }

    public void setSongTitle(String title) {
        songTitle.setText(title != null ? title : "Unknown Title");
    }

    public void setPerformerName(String artist) {
        performerName.setText(artist != null ? artist : "Unknown Artist");
    }
}