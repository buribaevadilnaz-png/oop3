import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class Bowling {
    private final Queue<Track> tracks = new LinkedList();
    private final Queue<PairOfShoes> shoesShelf = new LinkedList();

    public Bowling(int tracksNumber) {
        for(int i = 0; i < tracksNumber; ++i) {
            this.tracks.add(new Track(i + 1));
            this.shoesShelf.add(new PairOfShoes(42));
        }

    }

    public synchronized Track acquireTrack() {
        return (Track)this.tracks.poll();
    }

    public synchronized void releaseTrack(Track track) {
        System.out.printf("С дорожки №%d сняли бронь\n", track.getNumber());
        this.tracks.add(track);
    }

    public synchronized Set<PairOfShoes> acquireShoes(int number) {
        Set<PairOfShoes> shoes = new HashSet();

        for(int i = 0; i < number; ++i) {
            shoes.add((PairOfShoes)this.shoesShelf.poll());
        }

        return shoes;
    }

    public synchronized void releaseShoes(Set<PairOfShoes> shoes) {
        System.out.printf("В гардероб вернули %d пар обуви\n", shoes.size());
        this.shoesShelf.addAll(shoes);
    }
}
