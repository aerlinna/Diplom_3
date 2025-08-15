package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("{1}")
    protected void clickElement(By locator, String description) {
        driver.findElement(locator).click();
    }

    @Step("{1}")
    protected boolean isElementDisplayed(By locator, String description) {
        WebElement el = driver.findElement(locator);
        return el.isDisplayed();
    }
}
