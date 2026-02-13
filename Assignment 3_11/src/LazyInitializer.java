public class LazyInitializer implements Entity {
    private final int id;
    private Entity entity;

    public LazyInitializer(int id) {
        this.id = id;
    }

    @Override
    public int getId() {
        if (entity == null) {
            entity = VeryHeavyEntity.load(id);  // Ленивая инициализация
        }
        return entity.getId();  // Возвращаем id объекта
    }

    @Override
    public String find(String query) {
        if (entity == null) {
            entity = VeryHeavyEntity.load(id);  // Ленивая инициализация
        }
        return entity.find(query);  // Выполняем запрос на уже инициализированном объекте
    }
}
