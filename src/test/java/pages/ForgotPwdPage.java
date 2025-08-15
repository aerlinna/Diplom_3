package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPwdPage {

    private WebDriver driver;

    public ForgotPwdPage(WebDriver driver) {
        this.driver = driver;
    }

    public ForgotPwdPage enterEmail(String email) {
        driver.findElement(By.name("email")).sendKeys(email);
        return this;
    }

    public void clickRecoverButton() {
        driver.findElement(By.className("recover__submit")).click();
    }

    public LoginPage recoverPassword(String email) {
        enterEmail(email);
        clickRecoverButton();
        return new LoginPage(driver);
    }

    public LoginPage clickLoginLink() {
        driver.findElement(By.linkText("Войти")).click();
        return new LoginPage(driver);
    }

    public boolean isErrorDisplayed() {
        try {
            return driver.findElement(By.className("error_message")).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
