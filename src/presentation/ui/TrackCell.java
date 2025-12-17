package presentation.ui;

import business.Track;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class TrackCell extends ListCell<Track> {

    private final HBox root = new HBox(15);

    private final ImageView cover = new ImageView();
    private final VBox infoBox = new VBox(5);

    private final Label title = new Label();
    private final Label artist = new Label();
    private final Label duration = new Label();

    public TrackCell() {

        cover.setFitWidth(50);
        cover.setFitHeight(50);
        cover.setPreserveRatio(true);
        cover.setSmooth(true);

        title.getStyleClass().add("track-title");
        artist.getStyleClass().add("track-artist");
        duration.getStyleClass().add("track-duration");

        infoBox.getChildren().addAll(title, artist);
        HBox.setHgrow(infoBox, Priority.ALWAYS);

        root.setAlignment(Pos.CENTER_LEFT);
        root.getChildren().addAll(cover, infoBox, duration);

        getStyleClass().add("track-cell");
    }

    @Override
    protected void updateItem(Track track, boolean empty) {
        super.updateItem(track, empty);

        if (empty || track == null) {
            setGraphic(null);
        } else {
            title.setText(track.getTitle());
            artist.setText(track.getArtist());
            duration.setText(track.getFormattedDuration());

            Image img = track.getCoverImage() != null
                    ? track.getCoverImage()
                    : new Image("file:assets/defaultCover.png");

            cover.setImage(img);

            setGraphic(root);
        }
    }
}