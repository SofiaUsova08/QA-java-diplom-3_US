package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriversCreating {

    private WebDriver chromeDriver;
    private WebDriver yandexDriver;


    //метод для создания драйвера для браузера Chrome
    private WebDriver getChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        chromeDriver = new ChromeDriver(options);
        return chromeDriver;
    }

    // Метод для создания драйвера для Яндекс.Браузера
    private WebDriver getYandexBrowserDriver() {
        // Будем использовать ChromeDrive так как Яндекс.Браузер основан на том же движке, что и Google Chrome (Chromium)
        ChromeOptions options = new ChromeOptions();
        // Указываем путь до Яндекс браузера
        options.setBinary("/Applications/Yandex.app/Contents/MacOS/Yandex");
        options.addArguments("--no-sandbox");
        yandexDriver = new ChromeDriver(options);
        return yandexDriver;
    }

    public WebDriver getWebDriver(String browserName) {
        switch (browserName) {
            case "chrome":
                return getChromeDriver();
            case "yandex":
                return getYandexBrowserDriver();
        }
        return getYandexBrowserDriver();
    }

}
