package client;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CourierClient {

    private static final String COURIER_PATH = "/api/v1/courier";
    private static final String LOGIN_PATH = "/api/v1/courier/login";

    @Step("Создать курьера")
    public Response create(Object body) {
        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .post(COURIER_PATH);
    }

    @Step("Авторизоваться курьером")
    public Response login(Object body) {
        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .post(LOGIN_PATH);
    }

    @Step("Удалить курьера по id = {courierId}")
    public Response delete(int courierId) {
        return given()
                .delete(COURIER_PATH + "/" + courierId);
    }
}