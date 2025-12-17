package business;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Playlist {

    private final List<Track> tracks = new ArrayList<>(); // interne Liste aller Tracks
   
    private int index = 0;
    private boolean shuffle = false;
    private boolean repeat = false;
    private final Random random = new Random();
    private String name;

    public Playlist() {}
    public Playlist(String name) { this.name = name; }

    public String getName() { return name; }

    public void addTrack(Track t) {
        if (t != null) tracks.add(t);
    }

    public boolean isEmpty() {
        return tracks.isEmpty();
    }

    public List<Track> getTracks() {
        return Collections.unmodifiableList(tracks);
    }

    public void setShuffle(boolean on) { this.shuffle = on; }
    public boolean isShuffle() { return shuffle; }

    public void setRepeat(boolean on) { this.repeat = on; }
    public boolean isRepeat() { return repeat; }

    public Track getCurrent() {
        return tracks.isEmpty() ? null : tracks.get(index);
    }

    public Track next() {
        if (tracks.isEmpty()) return null;

        if (shuffle) {
            index = random.nextInt(tracks.size());
        } else {
            if (index < tracks.size() - 1) {
                index++;
            } else if (repeat) {
                index = 0;
            }
        }
        return getCurrent();
    }

    public Track previous() {
        if (tracks.isEmpty()) return null;

        if (index > 0) {
            index--;
        } else if (repeat) {
            index = tracks.size() - 1;
        }
        return getCurrent();
    }

    public void setCurrent(Track track) {
        int i = tracks.indexOf(track);
        if (i >= 0) index = i;
    }

    @Override
    public String toString() {
        return name;
    }
}
