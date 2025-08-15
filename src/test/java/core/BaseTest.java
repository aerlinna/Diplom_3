package core;

import api.UserClient;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public abstract class BaseTest {

    protected WebDriver driver;
    protected User user;
    protected String accessToken;
    protected UserClient userClient = new UserClient();

    @Before
    public void setUp() {
        String browserName = System.getProperty("browser", "CHROME").toUpperCase();
        BrowserType browserType;
        try {
            browserType = BrowserType.valueOf(browserName);
        } catch (IllegalArgumentException e) {
            browserType = BrowserType.CHROME;
        }

        driver = BrowserFactory.createDriver(browserType);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://stellarburgers.nomoreparties.site/");
    }

    @After
    public void tearDown() {
        if (accessToken != null && !accessToken.isEmpty()) {
            try {
                Response response = userClient.deleteUser(accessToken);
                System.out.println("Удаление пользователя: " + response.getStatusCode());
            } catch (Exception e) {
                System.out.println("Ошибка при удалении пользователя: " + e.getMessage());
            }
            accessToken = null;
        }

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
