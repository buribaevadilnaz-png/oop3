package move;

public class Swim implements move.MoveLogic {
    @Override
    public void move(String name) {
        System.out.println(name + " paddles with its fins.");
    }
}
