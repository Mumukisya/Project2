package org.example.clients;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.example.models.RegisterRequest;
import org.example.models.RegisterResponse;

import static io.restassured.RestAssured.given;

public class ApiClient {

    private static final String API_USER = "/api/auth/user";
    private static final String API_REGISTER = "/api/auth/register";

    private String token;

    public ApiClient() {
        RestAssured.baseURI = "https://stellarburgers.nomoreparties.site";
    }

    @Step("Создание пользователя {0}")
    public Response register(RegisterRequest registerRequest) {
        Response response = given()
                .header("Content-type", "application/json")
                .body(registerRequest)
                .post(API_REGISTER);
            token = response.as(RegisterResponse.class).getAccessToken();
        return response;
    }

    @Step("Удаление пользователя")
    public void delete() {
        given()
                .header("Authorization", token)
                .header("Content-type", "application/json")
                .delete(API_USER);
    }

}