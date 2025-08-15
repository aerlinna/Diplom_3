package core;

import api.UserClient;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;
import java.util.UUID;

public class UserService {

    private UserClient userClient;
    private UserSteps userSteps;
    private WebDriver driver;

    public UserService(WebDriver driver) {
        this.driver = driver;
        this.userClient = new UserClient();
        this.userSteps = new UserSteps(driver);
    }

    @Step("Создать случайного пользователя")
    public User createRandomUser() {
        String random = UUID.randomUUID().toString().substring(0, 8);
        return new User(
                "User" + random,
                "user" + random + "@example.com",
                "Password" + random
        );
    }

    @Step("Создать зарегистрированного пользователя через API")
    public User createAndRegisterUser() {
        User user = createRandomUser();
        userClient.createUser(user);
        return user;
    }

    @Step("Авторизовать пользователя через API")
    public String loginUser(User user) {
        return userClient.loginUser(user)
                .jsonPath()
                .getString("accessToken");
    }

    @Step("Удалить пользователя через API")
    public void deleteUser(String accessToken) {
        userClient.deleteUser(accessToken);
    }

    @Step("Регистрация пользователя через UI")
    public void registerUserViaUI(User user) {
        userSteps.registerUser(user);
    }

    @Step("Авторизация пользователя через UI через главную кнопку")
    public void loginUserViaMainButton(User user) {
        userSteps.loginUserViaMainButton(user);
    }

    @Step("Авторизация пользователя через UI через кнопку 'Личный кабинет'")
    public void loginUserViaAccountButton(User user) {
        userSteps.loginUserViaAccountButton(user);
    }
}
