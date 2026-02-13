import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;


public class Team implements Callable<Integer> {
    private final String title;
    private final Set<Bowler> members;
    private final Bowling bowling;

    public Team(String title, Bowling bowling) {
        this.members = new HashSet<>();
        this.title = title;
        this.bowling = bowling;

        int numberOfMembers = ThreadLocalRandom.current().nextInt(4, 10);
        for (int i = 0; i < numberOfMembers; i++) {
            this.members.add(new Bowler());
        }
    }

    @Override
    public Integer call() throws Exception {
        int moneySpent = 0;
        if (!stakeOutTrack() || !getShoes()) {
            return moneySpent;
        }

        moneySpent += play();
        finish();
        return moneySpent;
    }

    private boolean stakeOutTrack() {
        Track track = bowling.acquireTrack();
        if (track != null) {
            System.out.printf("Команда '%s' застолбила дорожку №%d за $%d\n", title, track.getNumber(), track.getPrice());
            return true;
        }

        System.out.printf("Для команды '%s' не нашлось свободной дорожки\n", title);
        return false;
    }

    private boolean getShoes() {
        Set<PairOfShoes> shoes = bowling.acquireShoes(members.size());
        if (shoes.isEmpty()) {
            System.out.printf("Команда '%s' не перешла\n", title);
            return false;
        }

        System.out.printf("Команда '%s' переобулась\n", title);
        return true;
    }

    private int play() {
        int spentMoney = ThreadLocalRandom.current().nextInt(5, 200);
        System.out.printf("Команда '%s' гоняет шары, заказывая еду и выпивку на $%d\n", title, spentMoney);
        try {
            TimeUnit.MILLISECONDS.sleep(spentMoney * 10L);
        } catch (InterruptedException ignored) {
        }
        return spentMoney;
    }

    private void finish() {
        Set<PairOfShoes> shoes = new HashSet<>();
        members.forEach(member -> shoes.add(member.returnShoes()));
        bowling.releaseShoes(shoes);
    }
}

