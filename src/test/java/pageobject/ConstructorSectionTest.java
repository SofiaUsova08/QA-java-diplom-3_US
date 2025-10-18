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
        //авторизуемся
        goToPersonalAccount();
        //сначало переходим в другой раздел, например Начинки
        constructorSection.toppingsClick();
        //Ждем появления ингридиента Мясо бессмертных моллюсков Protostomia (поможет определить что мы в разделе начинки)
        By meatOfImmortalShellfishProtostomia = constructorSection.getMeatOfImmortalShellfishProtostomia();
        waitHelper.waitForElementToBeVisibility(meatOfImmortalShellfishProtostomia);
        //затем переходим в раздел Булки
        constructorSection.bunsClick();
        //Получаем из класса геттером ингридиент Краторная булка N-200i
        By kratornayaBun = constructorSection.getKratornayaBun();
        //Проверяем что мы перешли в раздел при помощи переменной которая определяет виден ли ингридиент Краторная булка N-200i
        boolean isKratornayaBunDisplayed = driver.findElement(kratornayaBun).isDisplayed();

        assertTrue(isKratornayaBunDisplayed, "Ингридиент 'Краторная булка N-200i' не отображается после перехода в раздел Булки!");
    }

    @Test
    @Description("Тест для проверки перехода пользователя в раздел Соусы")
    public void shouldNavigateToSaucesSection(){
        // авторизуемся
        goToPersonalAccount();
        // Переходим в раздел Соусы
        constructorSection.saucesClick();
        //Получаем из класса геттером ингридиент Соус с шипами Антарианского плоскоходца
        By spikedSauceAntarianFlatWalker = constructorSection.getSpikedSauceAntarianFlatWalker();
        //Проверяем что мы перешли в раздел при помощи переменной которая определяет виден ли ингридиент
        boolean isSpiedSauceAntarianFlatWalkerDisplayed = driver.findElement(spikedSauceAntarianFlatWalker).isDisplayed();

        assertTrue(isSpiedSauceAntarianFlatWalkerDisplayed, "Ингридиент 'Соус с шипами Антарианского плоскоходца' не отображается после перехода в раздел Соусы!");
    }



    @Test
    @Description("Тест для проверки перехода пользователя в раздел Начинки")
    public void shouldNavigateToToppingsSection(){
        // авторизуемся
        goToPersonalAccount();
        // Переходим в раздел Начинки
        constructorSection.toppingsClick();
        //Получаем из класса геттером ингридиент Мясо бессмертных моллюсков Protostomia
        By meatOfImmortalShellfishProtostomia = constructorSection.getMeatOfImmortalShellfishProtostomia();
        //Проверяем что мы перешли в раздел при помощи переменной которая определяет виден ли ингридиент
        boolean isMeatOfImmortalShellfishProtostomiaDisplayed = driver.findElement(meatOfImmortalShellfishProtostomia).isDisplayed();

        assertTrue(isMeatOfImmortalShellfishProtostomiaDisplayed, "Ингридиент 'Мясо бессмертных моллюсков Protostomia' не отображается после перехода в раздел Начинки!");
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