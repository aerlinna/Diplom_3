package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AccountPage extends BasePage {

    private By logoutButton = By.xpath(".//button[text()='Выход']");
    private By orderButton = By.xpath(".//button[text()='Оформить заказ']");
    private By constructorButton = By.xpath(".//p[text()='Конструктор']/parent::a");
    private By logo = By.xpath(".//div[@class='AppHeader_header__logo__2D0X2']");

    private final int WAIT_TIME = 5; // время ожидания в секундах

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @Step("Клик по элементу '{elementName}'")
    public void click(String elementName) {
        By element = getElementByName(elementName);
        waitForVisibility(element);
        clickElement(element, "Клик по элементу " + elementName);
    }

    @Step("Проверка, что страница профиля открыта")
    public boolean isPageOpened() {
        return isElementVisible("logoutButton");
    }

    @Step("Проверка видимости элемента '{elementName}'")
    public boolean isElementVisible(String elementName) {
        By element = getElementByName(elementName);
        try {
            waitForVisibility(element);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private By getElementByName(String elementName) {
        switch (elementName) {
            case "logoutButton":
                return logoutButton;
            case "orderButton":
                return orderButton;
            case "constructorButton":
                return constructorButton;
            case "logo":
                return logo;
            default:
                throw new IllegalArgumentException("Элемент не найден: " + elementName);
        }
    }

    private void waitForVisibility(By element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIME));
        wait.until(ExpectedConditions.visibilityOfElementLocated(element));
    }
}
