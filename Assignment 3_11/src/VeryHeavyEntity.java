import java.util.concurrent.TimeUnit;

public class VeryHeavyEntity implements Entity {
    private final int id;

    private VeryHeavyEntity(int id) {
        try {
            TimeUnit.SECONDS.sleep(30);  // Имитируем долгую инициализацию
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        this.id = id;
    }

    public static VeryHeavyEntity load(int id) {
        System.out.println("Происходит инициализация данных...");
        VeryHeavyEntity entity = new VeryHeavyEntity(id);
        System.out.println("Инициализация данных завершена!");
        return entity;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String find(String query) {
        return "Nothing found.";  // Заглушка для поиска
    }
}
