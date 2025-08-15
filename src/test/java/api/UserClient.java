package api;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import core.User;

public class UserClient {

    private static final String BASE_URL = "https://stellarburgers.nomoreparties.site/api";

    static {
        RestAssured.baseURI = BASE_URL;
    }

    @Step("Создание пользователя через API")
    public Response createUser(User user) {
        return RestAssured.given()
                .contentType("application/json")
                .body(user)
                .when()
                .post("/auth/register")
                .then()
                .extract()
                .response();
    }

    @Step("Авторизация пользователя через API")
    public Response loginUser(User user) {
        return RestAssured.given()
                .contentType("application/json")
                .body(user)
                .when()
                .post("/auth/login")
                .then()
                .extract()
                .response();
    }

    @Step("Удаление пользователя через API")
    public Response deleteUser(String accessToken) {
        if (accessToken == null || accessToken.isEmpty()) {
            throw new IllegalArgumentException("Access token must not be null or empty");
        }
        return RestAssured.given()
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .delete("/auth/user")
                .then()
                .extract()
                .response();
    }
}
