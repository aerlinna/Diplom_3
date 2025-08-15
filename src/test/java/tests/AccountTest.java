package tests;

import core.BrowserFactory;
import core.BrowserType;
import core.User;
import core.UserService;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import pages.AccountPage;
import pages.HomePage;
import pages.LoginPage;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class AccountTest {

    @Parameterized.Parameter
    public BrowserType browserType;

    @Parameterized.Parameters(name = "Браузер: {0}")
    public static Collection<BrowserType> browsers() {
        return Arrays.asList(BrowserType.CHROME, BrowserType.YANDEX);
    }

    private WebDriver driver;
    private HomePage homePage;
    private AccountPage accountPage;
    private LoginPage loginPage;
    private UserService userService;
    private User user;
    private String accessToken;

    @Before
    @Step("Открываем браузер и загружаем главную страницу")
    public void setUp() {
        driver = BrowserFactory.createDriver(browserType);
        driver.get("https://stellarburgers.nomoreparties.site/");

        homePage = new HomePage(driver);
        accountPage = new AccountPage(driver);
        loginPage = new LoginPage(driver);
        userService = new UserService(driver);
        user = userService.createAndRegisterUser();
    }

    @Test
    @DisplayName("Переход в личный кабинет")
    @Description("Проверка, что после входа в личный кабинет открыта страница профиля и видна кнопка 'Выход'")
    public void GotoAccountTest() {
        performLogin();
        clickAccountButton();

        assertTrue("Страница профиля не открыта", accountPage.isPageOpened());
        assertTrue("Кнопка 'Выход' не отображается", accountPage.isElementVisible("logoutButton"));

        logout();
    }

    @Test
    @DisplayName("Переход в конструктор из личного кабинета")
    @Description("Проверка, что переход по кнопке 'Конструктор' из личного кабинета работает корректно")
    public void GoToConstructorTest() {
        performLogin();
        clickAccountButton();
        clickConstructorButton();
        checkOrderButtonVisible();
    }

    @Test
    @DisplayName("Переход на главную страницу через логотип")
    @Description("Проверка, что переход по логотипу из личного кабинета работает корректно")
    public void GoToLogoTest() {
        performLogin();
        clickAccountButton();
        clickLogo();
        checkOrderButtonVisible();
    }

    @After
    @Step("Закрытие браузера")
    public void tearDown() {
        if (accessToken != null) {
            userService.deleteUser(accessToken);
        }
        if (driver != null) {
            driver.quit();
        }
    }

    @Step("Выполнить логин")
    private void performLogin() {
        homePage.clickLoginButton();
        loginPage.enterEmail(user.getEmail());
        loginPage.enterPassword(user.getPassword());
        loginPage.clickLoginButton();
        assertTrue(homePage.isOrderButtonDisplayed());
        accessToken = userService.loginUser(user);
    }

    @Step("Клик по кнопке 'Личный кабинет'")
    private void clickAccountButton() {
        homePage.clickButton("accountButton");
    }

    @Step("Клик по кнопке 'Конструктор'")
    private void clickConstructorButton() {
        accountPage.click("constructorButton");
    }

    @Step("Клик по логотипу")
    private void clickLogo() {
        accountPage.click("logo");
    }

    @Step("Проверка, что кнопка 'Оформить заказ' видна")
    private void checkOrderButtonVisible() {
        assertTrue(homePage.isElementVisible("orderButton"));
    }

    @Step("Выход из личного кабинета")
    private void logout() {
        accountPage.click("logoutButton");
    }
}
