public class FlyingSpeakingHuman implements Creature {
    @Override
    public void move() {
        System.out.println("Man flaps his wings.");
    }

    @Override
    public void sound() {
        System.out.println("Man speaks.");
    }

    public void searchMeaningOfLife() {
        System.out.println("A person is looking for the meaning of life.");
    }
}
