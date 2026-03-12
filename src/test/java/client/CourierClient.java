package client;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.Courier;
import model.CourierCredentials;

import static io.restassured.RestAssured.given;

public class CourierClient {

    private static final String COURIER_PATH = "/api/v1/courier";
    private static final String LOGIN_PATH = "/api/v1/courier/login";

    public Response create(Courier courier) {
        return given()
                .contentType(ContentType.JSON)
                .body(courier)
                .post(COURIER_PATH);
    }

    public Response login(CourierCredentials credentials) {
        return given()
                .contentType(ContentType.JSON)
                .body(credentials)
                .post(LOGIN_PATH);
    }

    public Response delete(int courierId) {
        return given()
                .delete(COURIER_PATH + "/" + courierId);
    }
}