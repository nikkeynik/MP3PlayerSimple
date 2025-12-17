package presentation.ui;

import javafx.beans.property.DoubleProperty;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.input.MouseButton;
import javafx.stage.Popup;
import javafx.util.Duration;
import javafx.animation.PauseTransition;

public class VolumeUI {

    private final Button volumeButton;
    private final Slider volumeSlider;
    private final Popup popup;
    private final double defaultVolume = 0.7;
    private double lastVolume = defaultVolume;

    public VolumeUI() {
        // button
        volumeButton = new Button();
        volumeButton.setId("volume-button");
        volumeButton.getStyleClass().add("icon-button");

        // slider
        volumeSlider = new Slider(0, 1, defaultVolume);
        volumeSlider.setOrientation(javafx.geometry.Orientation.VERTICAL);
        volumeSlider.setPrefHeight(120);
        volumeSlider.setId("volume-slider");

        // popup
        popup = new Popup();
        popup.setAutoHide(true);
        popup.getContent().add(volumeSlider);

        // single double click
        PauseTransition clickTimer = new PauseTransition(Duration.millis(250));
        final boolean[] isDoubleClick = {false};

        volumeButton.setOnMouseClicked(event -> {
            if (event.getButton() != MouseButton.PRIMARY) return;

            if (event.getClickCount() == 2) {
                // DOUBLE CLICK - mute/unmute
                isDoubleClick[0] = true;
                muteToggle();
            } else {
                // SINGLE CLICK - show/hide slider
                isDoubleClick[0] = false;
                clickTimer.setOnFinished(e -> {
                    if (!isDoubleClick[0]) togglePopup();
                });
                clickTimer.playFromStart();
            }
        });
    }

    private void togglePopup() {
        if (popup.isShowing()) {
            popup.hide();
        } else {
            popup.show(volumeButton,
                    volumeButton.localToScreen(0, 0).getX(),
                    volumeButton.localToScreen(0, 0).getY() - volumeSlider.getPrefHeight() - 5
            );
        }
    }

    private void muteToggle() {
    if (volumeSlider.getValue() > 0) {
        lastVolume = volumeSlider.getValue();
        volumeSlider.setValue(0);
        updateVolumeIcon(true); 
    } else {
        volumeSlider.setValue(lastVolume);
        updateVolumeIcon(false);
    }
}

// css change
private void updateVolumeIcon(boolean muted) {
    if (muted) {
        if (!volumeButton.getStyleClass().contains("muted")) {
            volumeButton.getStyleClass().add("muted");
        }
    } else {
        volumeButton.getStyleClass().remove("muted");
    }
}


    // getters
    public Button getVolumeButton() {
        return volumeButton;
    }

    public Slider getVolumeSlider() {
        return volumeSlider;
    }

    public DoubleProperty volumeProperty() {
        return volumeSlider.valueProperty();
    }

    public double getDefaultVolume() {
        return defaultVolume;
    }

    //binding
    public void bindVolume(DoubleProperty externalVolumeProperty) {
        volumeSlider.valueProperty().bindBidirectional(externalVolumeProperty);
    }
}
