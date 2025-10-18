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

class NavigationInsidePersonalAccountTest {

    private DriversCreating driversCreating = new DriversCreating();
    private WebDriver driver;
    private Login login;
    private NavigationInsidePersonalAccount navigation;

    private String inputName = "Testregistration";
    private String inputEmail = "Testregistration@mail.ru";
    private String inputPassword = "Testregistration888";
    // переменная чтобы геттером в BeforeEach получить Кнопку/ссылку «Профиль» в личном кабинете, чтобы понять, что находимся именно в ЛК
    By profileButton;
    // новый локатор для кнопки "Оформить заказ" не создавали в классе NavigationInsidePersonalAccount,
    // переиспользуем  локатор из класса Login и сохраняем элемент в переменую внутри BeforeEach
    By checkoutButton;
    // создаем объект класса WaitHelper для дальнейшей инициализации внутри BeforeEach чтобы использовать ожижение в каждом тесте
    WaitHelper waitHelper;


    @BeforeEach
    public void setUp() {
        // Читаем браузер из файла
        String browser = ConfigReaderForSelectingBrowser.getBrowser();
        driver = driversCreating.getWebDriver(browser);
        login = new Login(driver);
        checkoutButton = login.getCheckoutButton();
        waitHelper = new WaitHelper(driver);
        navigation = new NavigationInsidePersonalAccount(driver);
        profileButton = navigation.getProfile();
        driver.get("https://stellarburgers.education-services.ru");
    }




    @Test
    @Description("Тест для проверки перехода пользователя в личный кабинет внутри авторизованной зоны")
    public void shouldNavigateToPersonalAccountWhenLoggedIn(){
        // авторизуемся и переходим в личный кабинет пользователя
        goToPersonalAccount();
        boolean isProfileButtonDisplayed = driver.findElement(profileButton).isDisplayed();

        assertTrue(isProfileButtonDisplayed, "Кнопка/ссылка 'Профиль' не отображается после перехода в Личный кабинет!");
    }



    @Test
    @Description("Тест для проверки перехода пользователя из личного кабинета в конструктор  внутри авторизованной зоны")
    public void shouldNavigateFromPersonalAccountToConstructor(){
        goToPersonalAccount();
        //Кликаем на кнопку/ссылку Конструктор
        navigation.constructorClick();
        // Ждем появления кнопки "Оформить заказ", это значит мы в авторизованной зоне в разделе Контсруктор
        waitHelper.waitForElementToBeVisibility(checkoutButton);
        boolean isCheckoutButtonDisplayed = driver.findElement(checkoutButton).isDisplayed();

        assertTrue(isCheckoutButtonDisplayed, "Кнопка 'Оформить заказ' не отображается после перехода в Конструктор!");
    }

    @Test
    @Description("Тест для проверки перехода пользователя из личного кабинета в конструктор через клик на логотип StellarBurgers, внутри авторизованной зоны")
    public void shouldNavigateFromStellarBurgersLogoToConstructor(){
        goToPersonalAccount();
        //Кликаем на логотип "StellarBurgers"
        navigation.stellarBurgersLogoClick();
        // Ждем появления кнопки "Оформить заказ", это значит мы в авторизованной зоне в разделе Контсруктор
        waitHelper.waitForElementToBeVisibility(checkoutButton);
        boolean isCheckoutButtonDisplayed = driver.findElement(checkoutButton).isDisplayed();

        assertTrue(isCheckoutButtonDisplayed, "Кнопка 'Оформить заказ' не отображается после перехода в Конструктор по клику на логотип StellarBurgers!");
    }


    @Test
    @Description("Тест для проверки Выхода из аккаунта по кнопке «Выйти» в личном кабинете.")
    public void shouldLogoutUserWhenClickingLogoutButtonInProfile(){
        goToPersonalAccount();
        //Кликаем на кнопку Выход в личном кабинете
        navigation.exitButtonClick();
        By enterButton = navigation.getEnterButton();
        // Ждем появления кнопки "Войти", это значит мы в неавторизованной зоне
        waitHelper.waitForElementToBeVisibility(enterButton);
        boolean isEnterButtonDisplayed = driver.findElement(enterButton).isDisplayed();

        assertTrue(isEnterButtonDisplayed, "Кнопка 'Войти' не отображается после выхода из аккаунта!");
    }




    //метод для шага авторизация пользователя и переход в личный кабинет пользователя (используется во всех тестах класса)
    public void goToPersonalAccount() {
        createNewUser(inputName, inputEmail, inputPassword);
        login.signInToAccountButtonClick();
        login.enter(inputEmail, inputPassword);
        // Ждём появления кнопки "Оформить заказ" это значит мы в авторизованной зоне
        waitHelper.waitForElementToBeVisibility(checkoutButton);
        // Кликаем на кнопку "Личный кабинет"
        navigation.personalAccountClick();
        // ждем появления кнопки/ссылки Профиль
        waitHelper.waitForElementToBeVisibility(profileButton);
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