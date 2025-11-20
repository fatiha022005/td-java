import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Playlist {
    private String name;
    private List<String> tracks;

    public Playlist(String name) {
        this.name = name;
        this.tracks = new ArrayList<>();
    }

    public void addTrack(String track) {
        tracks.add(track);
    }

    public int size() {
        return tracks.size();
    }

    public List<String> getTracks() {
        return Collections.unmodifiableList(tracks);
    }
}

public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist("Mes chansons");
        playlist.addTrack("Chanson 1");
        playlist.addTrack("Chanson 2");

        System.out.println("Nombre de morceaux : " + playlist.size());
        System.out.println("Morceaux : " + playlist.getTracks());

        // La ligne suivante provoquerait une exception car la liste est non modifiable
        // playlist.getTracks().add("Chanson 3");
    }
}
