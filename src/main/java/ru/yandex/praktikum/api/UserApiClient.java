package ru.yandex.praktikum.api;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import ru.yandex.praktikum.config.AppConfig;
import ru.yandex.praktikum.model.User;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    @Step("Зарегистрировать тестового пользователя через API и получить токен")
    public String registerUserAndGetToken(User user) {
        ValidatableResponse response = given()
                .baseUri(AppConfig.BASE_URL)
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(AppConfig.API_REGISTER)
                .then();
        return response.extract().path("accessToken");
    }

    @Step("Авторизовать тестового пользователя через API и получить токен")
    public String loginUserAndGetToken(User user) {
        ValidatableResponse response = given()
                .baseUri(AppConfig.BASE_URL)
                .contentType(ContentType.JSON)
                .body(Map.of("email", user.getEmail(), "password", user.getPassword()))
                .when()
                .post(AppConfig.API_LOGIN)
                .then();
        return response.extract().path("accessToken");
    }

    @Step("Удалить тестового пользователя через API")
    public void deleteUser(String accessToken) {
        if (accessToken != null) {
            try {
                given()
                        .baseUri(AppConfig.BASE_URL)
                        .header("Authorization", accessToken)
                        .when()
                        .delete(AppConfig.API_USER);
            } catch (Exception ignored) {
            }
        }
    }
}
