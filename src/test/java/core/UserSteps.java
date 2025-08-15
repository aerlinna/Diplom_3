package core;

import pages.*;
import org.openqa.selenium.WebDriver;

public class UserSteps {
    private WebDriver driver;

    public UserSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void registerUser(User user) {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        RegPage regPage = new RegPage(driver);

        homePage.clickLoginButton();
        loginPage.clickRegisterButton();
        regPage.register(user.getName(), user.getEmail(), user.getPassword());
    }

    public void loginUserViaMainButton(User user) {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.clickLoginButton();
        loginUser(loginPage, user);
    }

    public void loginUserViaAccountButton(User user) {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.clickAccountButton();
        loginUser(loginPage, user);
    }

    private void loginUser(LoginPage loginPage, User user) {
        loginPage.enterEmail(user.getEmail());
        loginPage.enterPassword(user.getPassword());
        loginPage.clickLoginButton();
    }
}
