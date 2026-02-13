public class CrawlingMeowingCat implements Creature {
    @Override
    public void move() {
        System.out.println("The cat crawls wriggly.");
    }

    @Override
    public void sound() {
        System.out.println("The cat meows.");
    }

    public void catchMice() {
        System.out.println("The cat catches mice.");
    }
}

