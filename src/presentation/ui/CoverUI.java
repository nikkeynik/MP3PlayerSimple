package presentation.ui;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

import java.io.ByteArrayInputStream;
import java.io.File;

public class CoverUI extends StackPane {

    private final ImageView cover;
    private final Image defaultCover;

    public CoverUI() {

        cover = new ImageView();
        cover.setPreserveRatio(true);

        cover.fitWidthProperty().bind(widthProperty().multiply(0.6)); //elastisch
        cover.fitHeightProperty().bind(cover.fitWidthProperty());

        //default cover
        File file = new File("assets/noCover.png");

        if (file.exists()) {
            defaultCover = new Image(file.toURI().toString());
        } else {
            System.err.println("assets/noCover.png nicht gefunden");
            defaultCover = null;
        }

        cover.setImage(defaultCover);

        getStyleClass().add("cover-ui"); //CSS
        cover.getStyleClass().add("cover-image");

        getChildren().add(cover);
    }

   // cover aus mp3
    public void setCover(byte[] data) {
        if (data != null) {
            cover.setImage(new Image(new ByteArrayInputStream(data)));
        } else {
            cover.setImage(defaultCover);
        }
    }
}
