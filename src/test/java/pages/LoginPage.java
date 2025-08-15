package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By emailField = By.name("name");
    private By passwordField = By.cssSelector("[name='Пароль']");
    private By loginButton = By.xpath("//*[text()='Войти']");
    private By registerButton = By.xpath("//*[text()='Зарегистрироваться']");
    private By forgotPasswordButton = By.xpath("//*[text()='Восстановить пароль']");
    private By loginLink = By.xpath("//*[text()='Войти']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Step("Ввести email: {email}")
    public void enterEmail(String email) {
        waitForEmailField();
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Ввести пароль: {password}")
    public void enterPassword(String password) {
        waitForPasswordField();
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Нажать кнопку Войти")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Нажать кнопку Зарегистрироваться")
    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    @Step("Нажать кнопку Восстановить пароль")
    public void clickForgotPasswordButton() {
        driver.findElement(forgotPasswordButton).click();
    }

    @Step("Нажать ссылку Войти")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    @Step("Ожидание поля email")
    public void waitForEmailField() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
    }

    @Step("Ожидание поля пароль")
    public void waitForPasswordField() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
    }

    @Step("Проверка, что открыта страница авторизации")
    public boolean isLoginPageOpen() {
        return driver.findElement(By.xpath("//h2[text()='Вход']")).isDisplayed();
    }
}
