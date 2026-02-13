//Внешн. библиотеки джава
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
//Объявление класса universe
public final class Universe {
    // Приватное статическое поле для хранения единственного экземпляра
    private static Universe instance;

    // Множество законов, которые нельзя изменять
    private final Set<String> laws = new HashSet<>();

    // Приватный конструктор, чтобы нельзя было создать объект напрямую
    private Universe() {
        System.out.println("Fine-tuning the immutable laws of the universe begins...");
        tune("speed of light");
        tune("gravitational constant");
        tune("Planck constant");
        tune("electron mass");
        tune("proton mass");
        tune("electron charge");
        System.out.println("Fine-tuning the immutable laws of the universe is over.");
    }

    // Статический метод для ленивой инициализации
    public static Universe getInstance() {
        if (instance == null) {
            instance = new Universe(); // Создаем объект только один раз
        }
        return instance;
    }

    // Возвращаем неизменяемое множество законов
    public Set<String> getLaws() {
        return Collections.unmodifiableSet(laws);
    }

    // Метод для настройки каждого закона
    private void tune(String law) {
        try {
            TimeUnit.SECONDS.sleep(1); // Инициация задержки
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Устанавливается " + law); // Добавляем закон в множество
        laws.add(law);
    }
}
