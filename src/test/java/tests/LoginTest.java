package tests;

import core.User;
import core.UserService;
import core.BrowserFactory;
import core.BrowserType;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import pages.HomePage;
import pages.LoginPage;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class LoginTest {

    private WebDriver driver;
    private UserService userService;
    private User user;
    private HomePage homePage;
    private LoginPage loginPage;
    private String accessToken;

    @Parameterized.Parameter(0)
    public BrowserType browserType;

    @Parameterized.Parameter(1)
    public String loginMethod;

    @Parameterized.Parameters(name = "Браузер: {0}, Вход через: {1}")
    public static Object[][] data() {
        return new Object[][]{
                {BrowserType.CHROME, "mainLoginButton"},
                {BrowserType.CHROME, "accountButton"},
                {BrowserType.CHROME, "registerButton"},
                {BrowserType.CHROME, "forgotPasswordButton"},
                {BrowserType.YANDEX, "mainLoginButton"},
                {BrowserType.YANDEX, "accountButton"},
                {BrowserType.YANDEX, "registerButton"},
                {BrowserType.YANDEX, "forgotPasswordButton"}
        };
    }

    @Before
    public void setUp() {
        driver = BrowserFactory.createDriver(browserType);
        driver.manage().window().maximize();
        driver.get("https://stellarburgers.nomoreparties.site/");
        userService = new UserService(driver);
        user = userService.createAndRegisterUser();
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            userService.deleteUser(accessToken);
        }
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Проверка входа через разные способы")
    public void loginTest() {
        performLoginMethod();
        loginPage.enterEmail(user.getEmail());
        loginPage.enterPassword(user.getPassword());
        loginPage.clickLoginButton();
        assertTrue(homePage.isOrderButtonDisplayed());
        accessToken = userService.loginUser(user);
    }

    @Step("Выполнить вход через метод: {loginMethod}")
    private void performLoginMethod() {
        switch (loginMethod) {
            case "mainLoginButton":
                homePage.clickLoginButton();
                break;
            case "accountButton":
                homePage.clickAccountButton();
                break;
            case "registerButton":
                homePage.clickLoginButton();
                loginPage.clickRegisterButton();
                loginPage.clickLoginLink();
                break;
            case "forgotPasswordButton":
                homePage.clickLoginButton();
                loginPage.clickForgotPasswordButton();
                loginPage.clickLoginLink();
                break;
        }
    }
}
