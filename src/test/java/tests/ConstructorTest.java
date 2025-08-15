package tests;

import io.qameta.allure.*;
import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import core.BrowserFactory;
import core.BrowserType;
import pages.HomePage;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
@Epic("Конструктор")
public class ConstructorTest {

    @Parameterized.Parameter
    public BrowserType browserType;

    @Parameterized.Parameters(name = "Браузер: {0}")
    public static Collection<BrowserType> browsers() {
        return Arrays.asList(BrowserType.CHROME, BrowserType.YANDEX);
    }

    private WebDriver driver;
    private HomePage homePage;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        driver = BrowserFactory.createDriver(browserType);
        driver.manage().window().maximize();
        driver.get("https://stellarburgers.nomoreparties.site/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        homePage = new HomePage(driver);
    }

    @Test
    @Story("Переход к разделу 'Булки'")
    @Description("Проверка перехода к разделу 'Булки'")
    @Severity(SeverityLevel.CRITICAL)
    public void bunsTest() {
        clickTabSafely("buns");
        assertTrue(homePage.isElementVisible("buns"));
    }

    @Test
    @Story("Переход к разделу 'Соусы'")
    @Description("Проверка перехода к разделу 'Соусы'")
    @Severity(SeverityLevel.CRITICAL)
    public void saucesTest() {
        clickTabSafely("sauces");
        assertTrue(homePage.isElementVisible("sauces"));
    }

    @Test
    @Story("Переход к разделу 'Начинки'")
    @Description("Проверка перехода к разделу 'Начинки'")
    @Severity(SeverityLevel.CRITICAL)
    public void fillingsTest() {
        clickTabSafely("fillings");
        assertTrue(homePage.isElementVisible("fillings"));
    }

    private void clickTabSafely(String tabName) {
        By locator = null;
        switch (tabName) {
            case "buns":
                locator = By.xpath("//*[text()='Булки']");
                break;
            case "sauces":
                locator = By.xpath("//*[text()='Соусы']");
                break;
            case "fillings":
                locator = By.xpath("//*[text()='Начинки']");
                break;
        }
        if (locator != null) {
            WebElement tab = driver.findElement(locator);
            wait.until(ExpectedConditions.elementToBeClickable(tab));
            try {
                tab.click();
            } catch (ElementClickInterceptedException e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", tab);
            }
        }
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
