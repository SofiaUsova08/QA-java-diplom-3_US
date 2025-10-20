package pageobject;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReaderForSelectingBrowser {

    private static Properties properties;

    // Этот блок выполнится один раз при первом использовании класса
    static {
        properties = new Properties();
        try (InputStream input = ConfigReaderForSelectingBrowser.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("Файл config.properties не найден!");
            }
            properties.load(input); // загружаем настройки

        } catch (IOException e) {
            throw new RuntimeException("Ошибка при чтении config.properties", e);
        }
    }

    // Метод, который вернёт название браузера
    public static String getBrowser() {
        return properties.getProperty("browser", "yandex"); // "yandex" — по умолчанию
    }
}