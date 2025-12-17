package business;

import java.io.IOException;

import com.mpatric.mp3agic.ID3v2;
import com.mpatric.mp3agic.InvalidDataException;
import com.mpatric.mp3agic.Mp3File;
import com.mpatric.mp3agic.UnsupportedTagException;

import javafx.scene.image.Image;

public class Track {
    private String filepath;
    private String title;
    private String artist;
    private String album;
    private int length;
    private byte[] albumCoverData;

    public Track(String filepath, String title, int length) {
        this.filepath = filepath;
        this.title = title;
        this.length = length;

        this.artist = "Unbekannt";
        this.album = "Unbekannt";
        this.albumCoverData = null;

        loadMetaData();
    }

    public Track(String filepath) {
        this(filepath, null, 0);
    }

    private void loadMetaData() {
        try {
            Mp3File mp3file = new Mp3File(filepath);

            if (mp3file.hasId3v2Tag()) {
                ID3v2 tag = mp3file.getId3v2Tag();

                if (tag.getTitle() != null && title == null) this.title = tag.getTitle();
                if (tag.getArtist() != null) this.artist = tag.getArtist();
                if (tag.getAlbum() != null) this.album = tag.getAlbum();

                byte[] imageData = tag.getAlbumImage();
                if (imageData != null) {
                    this.albumCoverData = imageData;
                    System.out.println("Album cover ist geladen: " + imageData.length + " bytes");
                }
            }

            
            if (length == 0) this.length = (int) mp3file.getLengthInSeconds();// Länge automatisch setzen, wenn nich angegeben

        } catch (IOException | UnsupportedTagException | InvalidDataException e) {
            System.out.println("Metadaten konnten nicht geladen werden für: " + filepath);
        }
    }

    public String getFilepath(){ 
        return filepath; 
    }
    public String getTitle(){ 
        return title; 
    }
    public String getArtist(){ 
        return artist; 
    }
    public String getAlbum(){ 
        return album; 
    }
    public int getLength(){ 
        return length; 
    }

     public byte[] getAlbumCoverData() {
        return albumCoverData;
    }

    public String getFormattedDuration() {
    int minutes = length / 60;
    int seconds = length % 60;
    return String.format("%d:%02d", minutes, seconds);
    }

    public Image getCoverImage() {
    if (albumCoverData == null) {
        return null;
    }
    return new Image(new java.io.ByteArrayInputStream(albumCoverData));
    }

    @Override
    public String toString() {
        return (artist != null ? artist : "") + " - " + (title != null ? title : filepath);
    }
}
