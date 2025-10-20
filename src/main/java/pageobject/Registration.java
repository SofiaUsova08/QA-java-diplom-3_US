package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Registration {
    private WebDriver driver;

    private By name = By.xpath("//label[text()='Имя']/ancestor::div[contains(@class, 'input')]/input");
    private By email = By.xpath("//label[text()='Email']/ancestor::div[contains(@class, 'input')]/input");
    private By password = By.name("Пароль");
    private By registrationButton = By.xpath("//button[text()='Зарегистрироваться']");
    private By enterButton = By.xpath("//button[text()='Войти']");
    private By errorMessageInvalidPassword = By.xpath("//p[text()='Некорректный пароль']");



    public Registration(WebDriver driver) {
        this.driver = driver;
    }

    //метод заполнения поля Имя
    public void setName(String inputName){
        driver.findElement(name).sendKeys(inputName);
    }
    //метод заполнения поля Email
    public void setEmail(String inputEmail) {
        driver.findElement(email).sendKeys(inputEmail);
    }
    //метод заполнения поля Password
    public void setPassword(String inputPassword) {
        driver.findElement(password).sendKeys(inputPassword);
    }
    //метод клика на кнопку "Зарегистрироваться"
    public void registrationButtonClick() {
        driver.findElement(registrationButton).click();
    }
    public By getEnterButton() {
        return enterButton;
    }
    public By getErrorMessageInvalidPassword() {
        return errorMessageInvalidPassword;
    }


    //метод/шаг регистрации пользователя в системе
    public void register(String inputName, String inputEmail, String inputPassword) {
        setName(inputName);
        setEmail(inputEmail);
        setPassword(inputPassword);
        registrationButtonClick();
    }




}
