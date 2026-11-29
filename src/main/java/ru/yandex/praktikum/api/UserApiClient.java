package ru.yandex.praktikum.api;

import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import ru.yandex.praktikum.config.AppConfig;
import ru.yandex.praktikum.model.User;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserApiClient {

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
