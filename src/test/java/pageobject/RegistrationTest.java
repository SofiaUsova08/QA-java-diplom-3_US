package pageobject;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.HashMap;
import java.util.Map;
import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationTest {

    private DriversCreating driversCreating = new DriversCreating();
    private WebDriver driver;
    private Registration registration;

    private String inputName = "Testregistration";
    private String inputEmail = "Testregistration@mail.ru";
    private String inputPassword = "Testregistration888";

    @BeforeEach
    public void setUp() {
        // Читаем браузер из файла
        String browser = ConfigReaderForSelectingBrowser.getBrowser();
        driver = driversCreating.getWebDriver(browser);
        registration = new Registration(driver);
        driver.get("https://stellarburgers.education-services.ru/register");
    }

    @Test
    public void CheckSuccessfulRegistration(){
        registration.register(inputName, inputEmail, inputPassword);
        By enterButton = registration.getEnterButton();
        // Ждём появления кнопки
        WaitHelper waitHelper = new WaitHelper(driver);
        waitHelper.waitForElementToBeVisibility(enterButton);
        // Проверяем отображение
        boolean isEnterButtonDisplayed = driver.findElement(enterButton).isDisplayed();
        assertTrue(isEnterButtonDisplayed, "Кнопка 'Войти' не отображается после регистрации!");
    }

    @ParameterizedTest
    @CsvSource({
            "Testregistration, Testregistration@mail.ru, h",
            "Testregistration, Testregistration@mail.ru, hhhhh",
            "Testregistration, Testregistration@mail.ru, hhh"
    })
    public void CheckErrorForIncorrectPassword(String name, String email, String password){
        registration.register(name, email, password);
        By errorMessageInvalidPasswordText = registration.getErrorMessageInvalidPassword();
        // Проверяем отображение
        boolean isErrorMessageInvalidPasswordDisplayed = driver.findElement(errorMessageInvalidPasswordText).isDisplayed();
        assertTrue(isErrorMessageInvalidPasswordDisplayed, "Ошибка 'Некорректный пароль' не отображается!");
    }



    // метод для шага "Логин пользователя в системе"
    @Step("Send POST request to /api/auth/login")
    public Response loginUser(String inputEmail, String inputPassword){
        // Создаём Map для хранения email и password и добавляем их в мапу а ее в body
        Map <String, String> authorizationData = new HashMap<>();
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
