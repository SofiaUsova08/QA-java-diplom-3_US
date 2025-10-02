package pageobject;

//Раздел «Конструктор» вынесла в отдельный класс,
// хотя внутри задания нужны тесты, по сути, только по навигации между ингридиентами
// но дальше в этот рздел логиччно добавить и другие проверки, клики на ингридиенты, перетаскивание и тд

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConstructorSection {

    private WebDriver driver;

    //локатор для раздела Булки
    private By buns = By.xpath("//span[text()='Булки']");
    //локатор для раздела Соусы
    private By  sauces = By.xpath("//span[text()='Соусы']");
    //локатор для раздела Начинки
    private By toppings = By.xpath("//span[text()='Начинки']");

    //локатор для элемента Краторная булка N-200i (поможет определить что мы в разделе булки)
    private By kratornayaBun = By.xpath("//p[text()='Краторная булка N-200i']");
    //локатор для элемента Соус с шипами Антарианского плоскоходца (поможет определить что мы в разделе соусы)
    private By spikedSauceAntarianFlatWalker = By.xpath("//p[text()='Соус с шипами Антарианского плоскоходца']");
    //локатор для элемента Мясо бессмертных моллюсков Protostomia (поможет определить что мы в разделе начинки)
    private By meatOfImmortalShellfishProtostomia = By.xpath("//p[text()='Мясо бессмертных моллюсков Protostomia']");


    public ConstructorSection(WebDriver driver) {
        this.driver = driver;
    }


    //метод клика на раздел Булки
    public void bunsClick() {
        driver.findElement(buns).click();
    }
    //метод клика на раздел Соусы
    public void saucesClick() {
        driver.findElement(sauces).click();
    }
    //метод клика на раздел Начинки
    public void toppingsClick() {
        driver.findElement(toppings).click();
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
