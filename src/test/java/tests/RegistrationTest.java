package tests;

import core.BrowserFactory;
import core.BrowserType;
import core.User;
import core.UserService;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import io.qameta.allure.junit4.DisplayName;
import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.HomePage;
import pages.LoginPage;
import pages.RegPage;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class RegistrationTest {

    @Parameterized.Parameter
    public BrowserType browserType;

    @Parameterized.Parameters(name = "Браузер: {0}")
    public static Collection<BrowserType> browsers() {
        return Arrays.asList(BrowserType.CHROME, BrowserType.YANDEX);
    }

    private WebDriver driver;
    private WebDriverWait wait;
    private HomePage homePage;
    private LoginPage loginPage;
    private RegPage regPage;
    private UserService userService;

    @Before
    public void setUp() {
        driver = BrowserFactory.createDriver(browserType);
        driver.get("https://stellarburgers.nomoreparties.site/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        regPage = new RegPage(driver);
        userService = new UserService(driver);
    }

    @Test
    @DisplayName("Регистрация нового пользователя")
    @Story("Регистрация")
    @Description("Проверка успешной регистрации с корректными данными")
    public void testRegSuccess() {
        User user = userService.createRandomUser();

        homePage.clickLoginButton();
        loginPage.clickRegisterButton();

        // Явное ожидание, чтобы страница регистрации успела загрузиться
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Регистрация']")));

        regPage.register(user.getName(), user.getEmail(), user.getPassword());

        // Явное ожидание, чтобы страница логина успела появиться после регистрации
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Вход']")));

        assertTrue("Страница авторизации не открылась после регистрации",
                loginPage.isLoginPageOpen());
    }

    @Test
    @DisplayName("Регистрация с коротким паролем")
    @Story("Регистрация")
    @Description("Проверка ошибки при регистрации с паролем < 6 символов")
    public void testRegShortPwd() {
        User user = new User(
                "User" + System.currentTimeMillis(),
                "user" + System.currentTimeMillis() + "@example.com",
                "12345"
        );

        homePage.clickLoginButton();
        loginPage.clickRegisterButton();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Регистрация']")));

        regPage.register(user.getName(), user.getEmail(), user.getPassword());

        assertTrue("Ошибка о коротком пароле не отображается",
                regPage.isPasswordErrorDisplayed());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
