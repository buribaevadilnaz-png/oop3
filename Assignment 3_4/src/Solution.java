public class Solution {
    public static void main(String[] args) {
        FlyingSpeakingCow cow = new FlyingSpeakingCow();
        cow.move();
        cow.sound();
        cow.giveMilk();

        SwimmingMeowingHuman human = new SwimmingMeowingHuman();
        human.move();
        human.sound();
        human.searchMeaningOfLife();
    }

    public static class SwimmingBarkingCat {
    }
}
