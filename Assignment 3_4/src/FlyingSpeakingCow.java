public class FlyingSpeakingCow implements Creature {
    @Override
    public void move() {
        System.out.println("The cow is flapping its wings.");
    }

    @Override
    public void sound() {
        System.out.println("The cow is talking.");
    }

    public void giveMilk() {
        System.out.println("Cow gives milk.");
    }
}
