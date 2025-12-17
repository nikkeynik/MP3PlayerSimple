package business;

import de.hsrm.mi.eibo.simpleplayer.SimpleAudioPlayer;
import de.hsrm.mi.eibo.simpleplayer.SimpleMinim;
import javafx.application.Platform;
import javafx.beans.property.*;

import java.io.File;

public class MP3Player {

    private final SimpleMinim minim;
    private SimpleAudioPlayer audio;
    private Playlist playlist;
    private Track loadedTrack;

    private boolean paused = false;

    private final DoubleProperty volume = new SimpleDoubleProperty(0.7); 

    // PROPERTIES
    private final BooleanProperty shuffle = new SimpleBooleanProperty(false);
    private final BooleanProperty repeat = new SimpleBooleanProperty(false);
    private final BooleanProperty playing = new SimpleBooleanProperty(false);

    private final ObjectProperty<Track> currentTrack = new SimpleObjectProperty<>();
    private final DoubleProperty currentTime = new SimpleDoubleProperty(0);
    private final DoubleProperty totalTime = new SimpleDoubleProperty(0);

    public MP3Player() {
        minim = new SimpleMinim(true);

        volume.addListener((obs, oldV, newV) -> setVolume(newV.floatValue()));
    }

    //  PLAYLIST 
    public void setPlaylist(Playlist p) {
        stop();
        this.playlist = p;
        this.loadedTrack = null;

        if (playlist != null) {
            playlist.setShuffle(shuffle.get());
            playlist.setRepeat(repeat.get());
        }
    }

    public Playlist getPlaylist() {
        return playlist;
    }

    public Track getCurrentTrack() {
        return playlist != null ? playlist.getCurrent() : null;
    }

    // PLAY / PAUSE
    public void play() {
        if (playlist == null || playlist.isEmpty()) return;

        Track t = playlist.getCurrent();
        if (t == null) return;

        if (paused && audio != null && t.equals(loadedTrack)) {
            audio.play();
            paused = false;
            playing.set(true);
            return;
        }

        playTrack(t);
    }

    public void pause() {
        if (audio != null && playing.get()) {
            audio.pause();
            paused = true;
            playing.set(false);
        }
    }

    public void stop() {
        paused = false;
        playing.set(false);

        if (audio != null) {
            audio.pause();
            audio = null;
        }
        loadedTrack = null;
        currentTrack.set(null);
        currentTime.set(0);
        totalTime.set(0);
    }

    // CONTROL 
    public synchronized void skip() {
        if (playlist == null) return;

        Track next = playlist.next();
        if (next != null) playTrack(next);
    }

    public synchronized void skipBack() {
        if (playlist == null) return;

        Track prev = playlist.previous();
        if (prev != null) playTrack(prev);
    }

    public void toggleShuffle() {
        shuffle.set(!shuffle.get());
        if (playlist != null) playlist.setShuffle(shuffle.get());
    }

    public void toggleRepeat() {
        repeat.set(!repeat.get());
        if (playlist != null) playlist.setRepeat(repeat.get());
    }

    // TRACK PLAY 
    private void playTrack(Track t) {
        stop();
        loadedTrack = t;
        currentTrack.set(t);
        currentTime.set(0);
        totalTime.set(t.getLength());

        try {
            File file = new File(t.getFilepath());
            if (!file.exists()) return;

            audio = minim.loadMP3File(t.getFilepath());
            if (audio == null) return;

            audio.play();
            playing.set(true);
            paused = false;

            new Thread(() -> {
                while (audio != null && playing.get()) {
                    try {
                        Thread.sleep(300);
                        currentTime.set(audio.position() / 1000.0);

                        if (audio.position() >= t.getLength() * 1000 - 200) { 
                            Platform.runLater(() -> {
                                if (repeat.get()) {
                                    playTrack(t);
                                } else {
                                    skip();
                                }
                            });
                            break;
                        }
                    } catch (InterruptedException ignored) {}
                }
            }).start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  VOLUME 
    public void setVolume(float value) {
        if (audio == null) return;

        if (value <= 0.0001f) {
            audio.setGain(-80); // mute
        } else {
            audio.setGain((float) (20 * Math.log10(value)));
        }
    }

    //  PROPERTY GETTERS 
    public BooleanProperty shuffleProperty() { return shuffle; }
    public BooleanProperty repeatProperty() { return repeat; }
    public DoubleProperty volumeProperty() { return volume; }
    public ReadOnlyBooleanProperty playingProperty() { return playing; }
    public ReadOnlyObjectProperty<Track> currentTrackProperty() { return currentTrack; }
    public ReadOnlyDoubleProperty currentTimeProperty() { return currentTime; }
    public ReadOnlyDoubleProperty totalTimeProperty() { return totalTime; }

    public boolean isPlaying() { return playing.get(); }
}
