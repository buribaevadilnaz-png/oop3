public class SwimmingBarkingCat implements Creature {
    @Override
    public void move() {
        System.out.println("The cat paddles with its fins.");
    }

    @Override
    public void sound() {
        System.out.println("The cat is barking.");
    }

    public void catchMice() {
        System.out.println("Cat catches mice.");
    }
}
