public class SwimmingMeowingHuman implements Creature {
    @Override
    public void move() {
        System.out.println("A person paddles with fins.");
    }

    @Override
    public void sound() {
        System.out.println("A person is meowing.");
    }

    public void searchMeaningOfLife() {
        System.out.println("A person is looking for the meaning of life.");
    }
}

