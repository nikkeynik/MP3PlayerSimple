package presentation.views;
import business.Track; 
import javafx.scene.control.ListView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import presentation.ui.TrackCell;

public class TrackView extends VBox{
    private ListView<Track> trackList;

    public TrackView() {
    trackList = new ListView<>();

    trackList.setCellFactory(list -> new TrackCell());

    VBox.setVgrow(trackList, Priority.ALWAYS);

    getChildren().add(trackList);
}

    public ListView<Track> getTrackList() {
        return trackList;
    }
}
