import java.util.List;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class Solution {
    public static void main(String[] args) throws Exception {
        Bowling bowling = new Bowling(9);
        Set<Team> teams = new HashSet<>();
        teams.add(new Team("Страйкмобиль", bowling));
        teams.add(new Team("Шаром покатить", bowling));
        teams.add(new Team("Девочки не играют", bowling));
        teams.add(new Team("Гранитные шары", bowling));
        teams.add(new Team("Balls of Thunder", bowling));

        ExecutorService executor = Executors.newCachedThreadPool();
        List<Future<Integer>> futures = executor.invokeAll(teams);
        executor.shutdown();

        int sum = 0;
        for (Future<Integer> future : futures) {
            sum += future.get();
        }

        System.out.println("Боулинг заработал $" + sum);
    }
}

