public class Solution {
    public static void main(String[] args) {
        // Получаем единственный экземпляр класса Universe
        Universe universe = Universe.getInstance();

        // Выводим законы, которые настроены
        System.out.println(universe.getLaws());

        // Пытаемся создать еще один экземпляр
        Universe anotherUniverse = Universe.getInstance();
        System.out.println(anotherUniverse); // Это будет тот же самый экземпляр

        // Проверка, что оба объекта — это один и тот же экземпляр
        System.out.println(universe == anotherUniverse); // Должно вывести true
    }
}
