package presentation;

import java.util.List;

import business.Playlist;
import business.PlaylistManager;
import business.Track;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PlaylistContext {

    private final PlaylistManager manager = new PlaylistManager();
    private final ObservableList<Playlist> playlists =
            FXCollections.observableArrayList();

    public PlaylistContext() {
        playlists.addAll(manager.loadAllPlaylists());

        boolean hasDefault = playlists.stream()
                .anyMatch(p -> "Default".equals(p.getName()));

        if (!hasDefault) {
            Playlist def = manager.createDefaultPlaylist();
            playlists.add(def);
        }
    }

    public ObservableList<Playlist> getPlaylists() {
        return playlists;
    }

    public Playlist createPlaylistWithTracks(
        String name,
        List<Track> tracks
) throws Exception {

    Playlist p = manager.createPlaylistWithTracks(name, tracks);
    playlists.add(p); 
    return p;
}
}
