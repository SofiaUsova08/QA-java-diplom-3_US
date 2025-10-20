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


//Класс для проверки переходов по разделам конструктора Булки, Соусы и Начинки в авторизованной зоне
//Можно написать аналогичный класс для проверки того же но в неавторизованной зоне,
// отличия будут только в том что не будет шага авторизации
class ConstructorSectionTest {

    private DriversCreating driversCreating = new DriversCreating();
    private WebDriver driver;
    private Login login;

    private String inputName = "Testregistration";
    private String inputEmail = "Testregistration@mail.ru";
    private String inputPassword = "Testregistration888";
    // новый локатор для кнопки "Оформить заказ" не создавали в классе NavigationInsidePersonalAccount,
    // переиспользуем  локатор из класса Login и сохраняем элемент в переменую внутри BeforeEach
    By checkoutButton;
    // создаем объект класса WaitHelper для дальнейшей инициализации внутри BeforeEach чтобы использовать ожижение в каждом тесте
    WaitHelper waitHelper;
    ConstructorSection constructorSection;


    @BeforeEach
    public void setUp() {
        // Читаем браузер из файла
        String browser = ConfigReaderForSelectingBrowser.getBrowser();
        driver = driversCreating.getWebDriver(browser);
        constructorSection = new ConstructorSection(driver);
        login = new Login(driver);
        checkoutButton = login.getCheckoutButton();
        waitHelper = new WaitHelper(driver);
        driver.get("https://stellarburgers.education-services.ru");
    }



    @Test
    @Description("Тест для проверки перехода пользователя в раздел Булки")
    public void shouldNavigateToBunsSection(){
        // авторизуемся
        goToPersonalAccount();
        // Сначала переходим в другой раздел (например, Соусы), чтобы убедиться, что мы НЕ в разделе Булки
        constructorSection.saucesClick();
        // Ждем, пока станет активным раздел Соусы
        waitHelper.waitForElementToBeVisibility(constructorSection.getSpikedSauceAntarianFlatWalker());
        assertTrue(constructorSection.isSaucesTabActive(), "Раздел Соусы не стал активным!");
        // Затем переходим в раздел Булки
        constructorSection.bunsClick();
        // Проверяем, что раздел Булки стал активным
        assertTrue(constructorSection.isBunsTabActive(), "Раздел Булки не стал активным после клика!");
    }

    @Test
    @Description("Тест для проверки перехода пользователя в раздел Соусы")
    public void shouldNavigateToSaucesSection(){
        // авторизуемся
        goToPersonalAccount();
        // Сначала переходим в другой раздел (например, Начинки), чтобы убедиться, что мы НЕ в разделе Соусы
        constructorSection.toppingsClick();
        // Ждем, пока станет активным раздел Начинки
        waitHelper.waitForElementToBeVisibility(constructorSection.getMeatOfImmortalShellfishProtostomia());
        assertTrue(constructorSection.isToppingsTabActive(), "Раздел Начинки не стал активным!");
        // Теперь переходим в раздел Соусы
        constructorSection.saucesClick();
        // Проверяем, что раздел Соусы стал активным
        assertTrue(constructorSection.isSaucesTabActive(), "Раздел Соусы не стал активным после клика!");
    }

    @Test
    @Description("Тест для проверки перехода пользователя в раздел Начинки")
    public void shouldNavigateToToppingsSection(){
        // авторизуемся
        goToPersonalAccount();
        // Сначала переходим в другой раздел (например, Булки), чтобы убедиться, что мы НЕ в разделе Начинки
        constructorSection.bunsClick();
        // Ждем, пока станет активным раздел Булки
        waitHelper.waitForElementToBeVisibility(constructorSection.getKratornayaBun());
        assertTrue(constructorSection.isBunsTabActive(), "Раздел Булки не стал активным!");
        // Теперь переходим в раздел Начинки
        constructorSection.toppingsClick();
        // Проверяем, что раздел Начинки стал активным
        assertTrue(constructorSection.isToppingsTabActive(), "Раздел Начинки не стал активным после клика!");
    }


    //метод для шага авторизация пользователя (используется во всех тестах класса)
    public void goToPersonalAccount() {
        createNewUser(inputName, inputEmail, inputPassword);
        login.signInToAccountButtonClick();
        login.enter(inputEmail, inputPassword);
        // Ждём появления кнопки "Оформить заказ" это значит мы в авторизованной зоне
        waitHelper.waitForElementToBeVisibility(checkoutButton);
    }


    // метод для шага "Создание пользователя" через API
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


    // метод для шага "Логин пользователя в системе" через API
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


    // метод для шага "Удаление пользователя" через API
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
