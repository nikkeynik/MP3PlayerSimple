package presentation.ui;

import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;

public class TimeUI extends HBox {

    private final Slider progressBar;
    private final Label timeLabelStart;
    private final Label timeLabelEnd;

    public TimeUI() {
        progressBar = new Slider(0, 0, 0);
        timeLabelStart = new Label("0:00");
        timeLabelEnd = new Label("0:00");

        getChildren().addAll(timeLabelStart, progressBar, timeLabelEnd);
        setId("time-view");
        setSpacing(10);
    }

    public Slider getProgressBar() {
        return progressBar;
    }

    public void setCurrentTime(String time) {
        timeLabelStart.setText(time);
    }

    public void setTotalTime(String time) {
        timeLabelEnd.setText(time);
    }
}
