package pageobject;


import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.ElementClickInterceptedException;

//класс для ожидания элементов на странице.
public class WaitHelper {
    private WebDriver driver;
    private WebDriverWait wait;

    //Конструктор класса
    public WaitHelper(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25)); // Универсальный таймаут
    }
    //Метод ожидает, пока элемент станет кликабельным, и возвращает его
    public WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    //Метод ожидает, пока элемент станет виден, и возвращает его
    public WebElement waitForElementToBeVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


}