package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavigationInsidePersonalAccount {
    private WebDriver driver;

    //локатор для кнопки "Личный кабинет"
    private By personalAccount = By.xpath("//p[text()='Личный Кабинет']");
    //локатор для Кнопки/ссылки "Конструктор"
    private By constructor = By.xpath("//p[text()='Конструктор']");
    // локатор для логотипа "StellarBurgers"
    private By stellarBurgersLogo = By.cssSelector("a[href='/']");
    // локатор для кнопки «Выйти» в личном кабинете
    private By exitButton = By.xpath("//button[text()='Выход']");



    //локатор для Кнопки/ссылки «Профиль» в личном кабинете, чтобы понять, что находимся именно в ЛК
    private By profile = By.cssSelector("a[href='/account/profile']");
    //локатор для Кнопки «Войти», чтобы понять, что находимся в неавторизованной зоне
    private By enterButton = By.xpath("//button[text()='Войти']");



    public NavigationInsidePersonalAccount(WebDriver driver) {
        this.driver = driver;
    }

    //геттер для получения Кнопки/ссылки Профиль
    public By getProfile() {
        return profile;
    }
    //геттер для получения Кнопки «Войти»
    public By getEnterButton() {
        return enterButton;
    }

                //методы для клика на кнопки переходов по разделам личного кабинета

    //метод клика на кнопку "Войти"
    public void personalAccountClick() {
        driver.findElement(personalAccount).click();
    }
    //метод клика на Кнопку/ссылку "Конструктор"
    public void constructorClick() {
        driver.findElement(constructor).click();
    }
    //метод клика на логотип "StellarBurgers"
    public void stellarBurgersLogoClick() {
        driver.findElement(stellarBurgersLogo).click();
    }
    //метод клика на кнопку «Выйти» в личном кабинете
    public void exitButtonClick() {
        driver.findElement(exitButton).click();
    }

}
