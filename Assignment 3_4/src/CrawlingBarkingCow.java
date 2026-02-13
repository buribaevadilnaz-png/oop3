public class CrawlingBarkingCow implements Creature {
    @Override
    public void move() {
        System.out.println("Cow crawls wriggly.");
    }

    @Override
    public void sound() {
        System.out.println("Cow barks.");
    }

    public void giveMilk() {
        System.out.println("Cow gives milk.");
    }
}

