package presentation.ui;

import javafx.beans.property.BooleanProperty;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class ControlUI extends HBox {
    private final Button playButton;
    private final Button nextButton;
    private final Button backButton;
    private final Button repeatButton;
    private final Button schuffleButton;

    public ControlUI() {
        getStyleClass().add("control-ui");

        // BACK
        backButton = new Button();
        backButton.getStyleClass().addAll("icon-button", "back");
        backButton.setId("back-button");

        // PLAY
        playButton = new Button();
        playButton.getStyleClass().addAll("icon-button", "play");
        playButton.setId("play-button");

        // NEXT
        nextButton = new Button();
        nextButton.getStyleClass().addAll("icon-button", "next");
        nextButton.setId("next-button");

        // REPEAT
        repeatButton = new Button();
        repeatButton.getStyleClass().addAll(
        "icon-button",
        "repeatOFF"   // startzustand
        );
        repeatButton.setId("repeat-button");

       // SHUFFLE
       schuffleButton = new Button();
       schuffleButton.getStyleClass().addAll(
        "icon-button",
        "schuffleOFF" // startzustand
     );
       schuffleButton.setId("schuffle-button");

        HBox leftGroup = new HBox(repeatButton);
        HBox centerGroup = new HBox(20, backButton, playButton, nextButton);
        HBox rightGroup = new HBox(schuffleButton);

        Region spacer1 = new Region();
        Region spacer2 = new Region();
        HBox.setHgrow(spacer1, Priority.ALWAYS);
        HBox.setHgrow(spacer2, Priority.ALWAYS);

        this.getChildren().addAll(leftGroup, spacer1, centerGroup, spacer2, rightGroup);
        this.setStyle("-fx-padding: 30;");
    }

    public void setPlayState(boolean playing) {
        playButton.getStyleClass().removeAll("play", "pause");
        if (playing) {
            playButton.getStyleClass().add("pause");
        } else {
            playButton.getStyleClass().add("play");
        }
    }
   // Repeat
public void setRepeatState(boolean on) {
    repeatButton.getStyleClass().remove("repeatON");
    repeatButton.getStyleClass().remove("repeatOFF");
    repeatButton.getStyleClass().add(on ? "repeatON" : "repeatOFF");
}

// Shuffle
public void setShuffleState(boolean on) {
    schuffleButton.getStyleClass().remove("schuffleON");
    schuffleButton.getStyleClass().remove("schuffleOFF");
    schuffleButton.getStyleClass().add(on ? "schuffleON" : "schuffleOFF");
}

    // getters
    public Button getRepeatButton() { return repeatButton; }
    public Button getBackButton() { return backButton; }
    public Button getPlayButton() { return playButton; }
    public Button getNextButton() { return nextButton; }
    public Button getSchuffleButton() { return schuffleButton; }

    public void bindRepeat(BooleanProperty repeatProperty) {
    repeatProperty.addListener((obs, oldVal, newVal) ->
        setRepeatState(newVal)
    );
}

public void bindShuffle(BooleanProperty shuffleProperty) {
    shuffleProperty.addListener((obs, oldVal, newVal) ->
        setShuffleState(newVal)
    );
}

}
