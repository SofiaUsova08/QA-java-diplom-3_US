package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login {
    private WebDriver driver;

    private By emailField = By.xpath("//label[text()='Email']/ancestor::div[contains(@class, 'input')]/input");
    private By passwordField = By.name("Пароль");


                //локаторы для точек входа на страницу авторизации

    //локатор для кнопки "Войти"
    private By enterButton = By.xpath("//button[text()='Войти']");
    //локатор для кнопки "Войти в аккаунт" на главной странице
    private By signInToAccountButton = By.xpath("//button[text()='Войти в аккаунт']");
    //локатор для кнопки "Личный Кабинет"
    private By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");
    //локатор для кнопки "Зарегистрироваться"
    private By registerButton = By.xpath("//a[text()='Зарегистрироваться']");
    //локатор для кнопки "Войти" на странице авторизации
    private By enterButtonOnTheAuthorizationPage = By.xpath("//a[text()='Войти']");
    //локатор для кнопки "Восстановить пароль" на странице авторизации
    private By restorePasswordButton = By.xpath("//a[text()='Восстановить пароль']");
    //локатор для кнопки "Войти" на странице Восстановление пароля
    private By enterButtonOnThePasswordRestorePage = By.xpath("//p[contains(text(), 'Вспомнили пароль?')]//a[text()='Войти']");


    //локатор для кнопки "Оформить заказ"
    private By checkoutButton = By.xpath("//button[text()='Оформить заказ']");


    public Login(WebDriver driver) {
        this.driver = driver;
    }


    //метод заполнения поля Email
    public void setEmailField(String inputEmail) {
        driver.findElement(emailField).sendKeys(inputEmail);
    }
    //метод заполнения поля Password
    public void setPasswordField(String inputEmail) {
        driver.findElement(passwordField).sendKeys(inputEmail);
    }

                //методы для клика на кнопки входа на страницу авторизации

    //метод клика на кнопку "Войти"
    public void enterButtonClick() {
        driver.findElement(enterButton).click();
    }
    //метод клика на кнопку "Войти в аккаунт" на главной странице
    public void signInToAccountButtonClick() {
        driver.findElement(signInToAccountButton).click();
    }
    //метод клика на кнопку "Личный Кабинет" на главной странице
    public void personalAccountButtonClick() {
        driver.findElement(personalAccountButton).click();
    }
    //метод клика на кнопку "Зарегистрироваться" на странице авторизации
    public void registerButtonClick() {
        driver.findElement(registerButton).click();
    }
    //метод клика на кнопку "Войти" на странице авторизации
    public void enterButtonOnTheAuthorizationPageClick() {
        driver.findElement(enterButtonOnTheAuthorizationPage).click();
    }
    //метод клика на кнопку "Восстановить пароль" на странице авторизации
    public void restorePasswordButtonClick() {
        driver.findElement(restorePasswordButton).click();
    }
    //метод клика на кнопку "Войти" на странице Восстановление пароля
    public void enterButtonOnThePasswordRestorePageClick() {
        driver.findElement(enterButtonOnThePasswordRestorePage).click();
    }



    public By getCheckoutButton() {
        return checkoutButton;
    }


    //метод/шаг Входа пользователя в систему
    public void enter(String inputEmail, String inputPassword){
        setEmailField(inputEmail);
        setPasswordField(inputPassword);
        enterButtonClick();
    }

}
