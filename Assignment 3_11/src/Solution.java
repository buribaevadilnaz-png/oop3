public class Solution {
    public static void main(String[] args) {
        Entity entity = new LazyInitializer(10001);
        System.out.println(entity.getId());  // Инициализация произойдет при первом запросе
        System.out.println(entity.find("John"));
    }
}

