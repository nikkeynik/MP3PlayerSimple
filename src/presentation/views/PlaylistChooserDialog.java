package presentation.views;

import javafx.scene.control.*;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.collections.ObservableList;

public class PlaylistChooserDialog extends Dialog<String> {

    private final ComboBox<String> playlistComboBox;
    private final TextField newPlaylistField;

    public PlaylistChooserDialog(ObservableList<?> playlists) {

        setTitle("Playlist auswählen");
        setHeaderText("Song zur Playlist hinzufügen");

        DialogPane pane = getDialogPane();

        pane.getStylesheets().add(getClass().getResource("/presentation/style.css").toExternalForm());
        pane.getStyleClass().add("playlist-dialog-pane");

        playlistComboBox = new ComboBox<>();
        playlists.forEach(p -> playlistComboBox.getItems().add(p.toString()));

        newPlaylistField = new TextField();
        newPlaylistField.setPromptText("Name der neuen Playlist");

        playlistComboBox.setMaxWidth(Double.MAX_VALUE);
        newPlaylistField.setMaxWidth(Double.MAX_VALUE);

        VBox.setVgrow(playlistComboBox, Priority.NEVER);
        VBox.setVgrow(newPlaylistField, Priority.NEVER);

        VBox box = new VBox(
             10,
                new Label("Existierende Playlisten:"), 
                playlistComboBox,
                new Label("Neue Playlist erstellen:"),
                newPlaylistField
        );
        box.getStyleClass().add("playlist-dialog-content"); 
        pane.setContent(box);

        ButtonType ok = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        pane.getButtonTypes().addAll(ok, ButtonType.CANCEL);

        setResultConverter(btn -> {
            if (btn == ok) {
                if (!newPlaylistField.getText().trim().isEmpty()) {
                    return newPlaylistField.getText().trim();
                }
                return playlistComboBox.getValue();
            }
            return null;
        });
    }

    public ComboBox<String> getPlaylistComboBox() {
        return playlistComboBox;
    }

    public TextField getNewPlaylistField() {
        return newPlaylistField;
    }
}
