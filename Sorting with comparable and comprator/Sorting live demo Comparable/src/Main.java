import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Song> songs = new ArrayList<>();

        songs.add(new Song("Night after Night"));
        songs.add(new Song("Ojos Tristes"));
        songs.add(new Song("505"));
        songs.add(new Song("Finger Nails"));

        songs.sort((s1, s2) -> Integer.compare(s1.getTitle().length(), s2.getTitle().length()));
        System.out.println("Songs sorted by title length: ");


        for (Song song: songs){
            System.out.println(song);
        }

    }
}