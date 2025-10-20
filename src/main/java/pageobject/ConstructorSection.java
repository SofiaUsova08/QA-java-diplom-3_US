package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ConstructorSection {

    private WebDriver driver;
    private WaitHelper waitHelper;

    //локатор для раздела Булки
    private By buns = By.xpath("//span[text()='Булки']");
    //локатор для раздела Соусы
    private By sauces = By.xpath("//span[text()='Соусы']");
    //локатор для раздела Начинки
    private By toppings = By.xpath("//span[text()='Начинки']");

    // Локаторы для активных вкладок (проверяем наличие класса tab_tab_type_current__2BEPc)
    private By activeBunsTab = By.xpath("//div[contains(@class, 'tab_tab_type_current__2BEPc')]//span[text()='Булки']");
    private By activeSaucesTab = By.xpath("//div[contains(@class, 'tab_tab_type_current__2BEPc')]//span[text()='Соусы']");
    private By activeToppingsTab = By.xpath("//div[contains(@class, 'tab_tab_type_current__2BEPc')]//span[text()='Начинки']");

    //локатор для элемента Краторная булка N-200i
    private By kratornayaBun = By.xpath("//p[text()='Краторная булка N-200i']");
    //локатор для элемента Соус с шипами Антарианского плоскоходца
    private By spikedSauceAntarianFlatWalker = By.xpath("//p[text()='Соус с шипами Антарианского плоскоходца']");
    //локатор для элемента Мясо бессмертных моллюсков Protostomia
    private By meatOfImmortalShellfishProtostomia = By.xpath("//p[text()='Мясо бессмертных моллюсков Protostomia']");

    public ConstructorSection(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
    }

    //метод клика на раздел Булки с JavaScript
    public void bunsClick() {
        clickWithJS(buns);
    }

    //метод клика на раздел Соусы с JavaScript
    public void saucesClick() {
        clickWithJS(sauces);
    }

    //метод клика на раздел Начинки с JavaScript
    public void toppingsClick() {
        clickWithJS(toppings);
    }

    // Вспомогательный метод для клика через JavaScript
    private void clickWithJS(By locator) {
        WebElement element = waitHelper.waitForElementToBeClickable(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

        // Небольшая пауза для стабилизации
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Методы для проверки активных разделов
    public boolean isBunsTabActive() {
        return !driver.findElements(activeBunsTab).isEmpty();
    }

    public boolean isSaucesTabActive() {
        return !driver.findElements(activeSaucesTab).isEmpty();
    }

    public boolean isToppingsTabActive() {
        return !driver.findElements(activeToppingsTab).isEmpty();
    }

    //геттеры получения ингридиентов
    public By getKratornayaBun() {
        return kratornayaBun;
    }
    public By getSpikedSauceAntarianFlatWalker() {
        return spikedSauceAntarianFlatWalker;
    }
    public By getMeatOfImmortalShellfishProtostomia() {
        return meatOfImmortalShellfishProtostomia;
    }
}