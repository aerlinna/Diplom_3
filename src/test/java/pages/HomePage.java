package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    private WebDriver driver;

    private By loginButton = By.cssSelector(".button_button__33qZ0");
    private By orderButton = By.cssSelector(".button_button__33qZ0");
    private By accountButton = By.xpath("//*[text()='Личный Кабинет']");
    private By constructorButton = By.xpath("//*[text()='Конструктор']");
    private By logo = By.cssSelector(".AppHeader_header__logo__2D0X2");

    private By buns = By.xpath("//*[text()='Булки']");
    private By sauces = By.xpath("//*[text()='Соусы']");
    private By fillings = By.xpath("//*[text()='Начинки']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickButton(String name) {
        switch (name) {
            case "accountButton":
                driver.findElement(accountButton).click();
                break;
            case "constructorButton":
                driver.findElement(constructorButton).click();
                break;
            case "logo":
                driver.findElement(logo).click();
                break;
        }
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public void clickAccountButton() {
        driver.findElement(accountButton).click();
    }

    public boolean isElementVisible(String name) {
        try {
            WebElement el = null;
            switch (name) {
                case "orderButton":
                    el = driver.findElement(orderButton);
                    break;
                case "buns":
                    el = driver.findElement(buns);
                    break;
                case "sauces":
                    el = driver.findElement(sauces);
                    break;
                case "fillings":
                    el = driver.findElement(fillings);
                    break;
            }
            return el != null && el.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOrderButtonDisplayed() {
        return isElementVisible("orderButton");
    }
}
