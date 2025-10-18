package pageobject;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import jdk.jfr.Description;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

class LoginTest {
    private DriversCreating driversCreating = new DriversCreating();
    private WebDriver driver;
    private Login login;

    private String inputName = "Testregistration";
    private String inputEmail = "Testregistration@mail.ru";
    private String inputPassword = "Testregistration888";


    @BeforeEach
    public void setUp() {
        // Читаем браузер из файла
        String browser = ConfigReaderForSelectingBrowser.getBrowser();
        driver = driversCreating.getWebDriver(browser);
        login = new Login(driver);
        driver.get("https://stellarburgers.education-services.ru");
    }

    @Test
    @Description("Тест для проверки входа в аккаунт по кнопке «Войти в аккаунт» на главной странице")
    public void shouldLoginSuccessfullyViaSignInButtonOnMainPage(){
        createNewUser(inputName, inputEmail, inputPassword);
        login.signInToAccountButtonClick();
        login.enter(inputEmail, inputPassword);
        By checkoutButton = login.getCheckoutButton();
        // Ждём появления кнопки
        WaitHelper waitHelper = new WaitHelper(driver);
        waitHelper.waitForElementToBeVisibility(checkoutButton);
        boolean isCheckoutButtonDisplayed = driver.findElement(checkoutButton).isDisplayed();

        assertTrue(isCheckoutButtonDisplayed, "Кнопка 'Оформить заказ' не отображается после авторизации!");
    }

    @Test
    @Description("Тест для проверки входа в аккаунт по кнопке «Личный Кабинет» на главной странице")
    public void shouldLoginSuccessfullyViaPersonalAccountButton(){
        createNewUser(inputName, inputEmail, inputPassword);
        login.personalAccountButtonClick();
        login.enter(inputEmail, inputPassword);
        By checkoutButton = login.getCheckoutButton();
        // Ждём появления кнопки
        WaitHelper waitHelper = new WaitHelper(driver);
        waitHelper.waitForElementToBeVisibility(checkoutButton);
        boolean isCheckoutButtonDisplayed = driver.findElement(checkoutButton).isDisplayed();

        assertTrue(isCheckoutButtonDisplayed, "Кнопка 'Оформить заказ' не отображается после авторизации!");
    }

    @Test
    @Description("Тест для проверки входа в аккаунт по кнопке «Зарегистрироваться» на странице авторизации")
    public void shouldLoginSuccessfullyViaLoginLinkOnRegistrationPage(){
        createNewUser(inputName, inputEmail, inputPassword);
        login.personalAccountButtonClick();
        login.registerButtonClick();
        login.enterButtonOnTheAuthorizationPageClick();
        login.enter(inputEmail, inputPassword);
        By checkoutButton = login.getCheckoutButton();
        // Ждём появления кнопки
        WaitHelper waitHelper = new WaitHelper(driver);
        waitHelper.waitForElementToBeVisibility(checkoutButton);
        boolean isCheckoutButtonDisplayed = driver.findElement(checkoutButton).isDisplayed();

        assertTrue(isCheckoutButtonDisplayed, "Кнопка 'Оформить заказ' не отображается после авторизации!");
    }

    @Test
    @Description("Тест для проверки входа в аккаунт по кнопке «Восстановить пароль» на странице авторизации")
    public void shouldLoginSuccessfullyViaRestorePasswordButton(){
        createNewUser(inputName, inputEmail, inputPassword);
        login.signInToAccountButtonClick();
        login.restorePasswordButtonClick();
        login.enterButtonOnThePasswordRestorePageClick();
        login.enter(inputEmail, inputPassword);
        By checkoutButton = login.getCheckoutButton();
        // Ждём появления кнопки
        WaitHelper waitHelper = new WaitHelper(driver);
        waitHelper.waitForElementToBeVisibility(checkoutButton);
        boolean isCheckoutButtonDisplayed = driver.findElement(checkoutButton).isDisplayed();

        assertTrue(isCheckoutButtonDisplayed, "Кнопка 'Оформить заказ' не отображается после авторизации!");
    }


    // метод для шага "Создание пользователя"
    @Step("Send POST request to /api/auth/register")
    public Response createNewUser(String inputName, String inputEmail, String inputPassword){

        // Создаём Map для хранения данных пользователя и добавляем их в мапу а ее в body
        Map<String, String> userData = new HashMap<>();
        userData.put("name", inputName);
        userData.put("email", inputEmail);
        userData.put("password", inputPassword);

        Response response = given()
                .header("Content-type", "application/json")
                .body(userData)
                .post("https://stellarburgers.education-services.ru/api/auth/register");
        return response;
    }


    // метод для шага "Логин пользователя в системе"
    @Step("Send POST request to /api/auth/login")
    public Response loginUser(String inputEmail, String inputPassword){
        // Создаём Map для хранения email и password и добавляем их в мапу а ее в body
        Map<String, String> authorizationData = new HashMap<>();
        authorizationData.put("email", inputEmail);
        authorizationData.put("password", inputPassword);

        Response response = given()
                .header("Content-type", "application/json")
                .body(authorizationData)
                .post("https://stellarburgers.education-services.ru/api/auth/login");
        return response;
    }


    // метод для шага "Удаление пользователя"
    @Step("Send DELETE request to /api/auth/user")
    public void deleteUser(){
        //Сначала вызываем loginUser чтобы получить accessToken, нужен для удаления
        Response loginResponse = loginUser(inputEmail, inputPassword);
        // Проверяем, успешен ли был логин, если да, удаляем пользователя
        if (loginResponse.then().extract().statusCode() == 200) {
            String accessToken = loginResponse.then().extract().path("accessToken");
            given()
                    .header("Content-type", "application/json")
                    .header("Authorization", accessToken)
                    .delete("https://stellarburgers.education-services.ru/api/auth/user");
        }
        // Если логин не успешен, ничего не делаем
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
        deleteUser();
    }
}