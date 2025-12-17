package business;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistManager {

    private final String playlistsDir = "playlisten";
    private final String musicDir = "music";

    public Playlist createDefaultPlaylist() {
        File playlistFolder = new File(playlistsDir);
        if (!playlistFolder.exists()) playlistFolder.mkdirs();

        File defaultFile = new File(playlistsDir + "/Default.m3u");

        if (!defaultFile.exists()) {
            File musicFolder = new File(musicDir);
            if (!musicFolder.exists() || !musicFolder.isDirectory()) {
                System.out.println("Music folder not found: " + musicDir);
                return new Playlist("Default");
            }

            File[] mp3Files = musicFolder.listFiles((d, name) -> name.toLowerCase().endsWith(".mp3"));
            if (mp3Files == null || mp3Files.length == 0) {
                System.out.println("No MP3 files found in music folder.");
                return new Playlist("Default");
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(defaultFile))) {
                for (File mp3 : mp3Files) {
                    String title = mp3.getName().replace(".mp3", "");
                    writer.write("#EXTINF:0," + title + "\n");
                    writer.write(musicDir + "/" + mp3.getName() + "\n");
                }
            } catch (IOException e) {
                System.out.println("Fehler beim Erstellen Default Playlist: " + e.getMessage());
            }
        }

        return loadM3U(defaultFile.getAbsolutePath());
    }

    public Playlist createPlaylist(String name) throws IOException {
    File dir = new File(playlistsDir);
    if (!dir.exists()) dir.mkdirs();

    File file = new File(dir, name + ".m3u");

    if (file.exists()) {
        throw new IOException("Playlist already exists");
    }

    file.createNewFile();
    return loadM3U(file.getAbsolutePath());
}

    public Playlist loadM3U(String filename) {
        Playlist playlist = new Playlist(new File(filename).getName().replace(".m3u",""));
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            String title = null;
            int length = 0;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("#EXTINF:")) {
                    try {
                        String info = line.substring(8);
                        String[] parts = info.split(",", 2);
                        length = Integer.parseInt(parts[0]);
                        title = parts.length > 1 ? parts[1].trim() : "Unbekannt";
                    } catch (Exception e) { title = "Unbekannt"; length = 0; }
                } else if (!line.isEmpty() && !line.startsWith("#")) {
                    Track track = new Track(line, title, length);
                    playlist.addTrack(track);
                    title = null;
                    length = 0;
                }
            }
        } catch (IOException e) { System.out.println("Fehler beim Laden der Playlist: " + e.getMessage()); }

        return playlist;
    }

    public Playlist createPlaylistFrom(
        String name,
        Playlist source
) throws IOException {

    File dir = new File(playlistsDir);
    if (!dir.exists()) dir.mkdirs();

    File file = new File(dir, name + ".m3u");
    if (file.exists()) {
        throw new IOException("Playlist already exists");
    }

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
        for (Track t : source.getTracks()) {
            writer.write("#EXTINF:" + t.getLength() + "," + t.getTitle());
            writer.newLine();
            writer.write(t.getFilepath());
            writer.newLine();
        }
    }

    return loadM3U(file.getAbsolutePath());
}


    public List<Playlist> loadAllPlaylists() {
        List<Playlist> playlists = new ArrayList<>();
        File dir = new File(playlistsDir);
        if (!dir.exists()) dir.mkdirs();

        File[] files = dir.listFiles((d, name) -> name.toLowerCase().endsWith(".m3u"));
        if (files == null) return playlists;

        for (File file : files) {
            Playlist playlist = loadM3U(file.getAbsolutePath());
            if (playlist != null && !playlist.isEmpty()) playlists.add(playlist);
        }

        return playlists;
    }

    public Playlist createPlaylistWithTracks(
        String name,
        List<Track> tracks
) throws IOException {

    File dir = new File(playlistsDir);
    if (!dir.exists()) dir.mkdirs();

    File file = new File(dir, name + ".m3u");
    if (file.exists()) {
        throw new IOException("Playlist already exists");
    }

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
        for (Track t : tracks) {
            writer.write("#EXTINF:" + t.getLength() + "," + t.getTitle());
            writer.newLine();
            writer.write(t.getFilepath());
            writer.newLine();
        }
    }

    return loadM3U(file.getAbsolutePath());
}
}
