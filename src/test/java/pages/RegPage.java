package pages;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegPage {

    private WebDriver driver;

    private By nameField = By.cssSelector("[name='name']");
    private By emailField = By.xpath("//*[@id='root']/div/main/div/form/fieldset[2]/div/div/input");
    private By passwordField = By.cssSelector("[name='Пароль']");
    private By registrationButton = By.cssSelector(".button_button__33qZ0");
    private By textError = By.cssSelector(".input__error");
    private By loginLink = By.cssSelector(".Auth_link__1fOlj");

    public RegPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickName() {
        driver.findElement(nameField).click();
    }

    public void enterName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    public void clickEmail() {
        driver.findElement(emailField).click();
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void clickPassword() {
        driver.findElement(passwordField).click();
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickRegisterButton() {
        driver.findElement(registrationButton).click();
    }

    public LoginPage register(String name, String email, String password) {
        clickName();
        enterName(name);
        clickEmail();
        enterEmail(email);
        clickPassword();
        enterPassword(password);
        clickRegisterButton();
        return new LoginPage(driver);
    }

    public LoginPage clickLoginLink() {
        driver.findElement(loginLink).click();
        return new LoginPage(driver);
    }

    public boolean isErrorDisplayed() {
        try {
            return driver.findElement(textError).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    @Step("Проверка, что отображается ошибка о некорректном пароле")
    public boolean isPasswordErrorDisplayed() {
        return driver.findElement(By.xpath("//p[contains(text(),'Некорректный пароль')]")).isDisplayed();
    }


}
