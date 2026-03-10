package tests;

import client.CourierClient;
import generator.CourierGenerator;
import model.Courier;
import model.CourierCredentials;
import org.junit.After;
import org.junit.Test;
import utils.RestAssuredConfig;

import static constants.ApiMessages.LOGIN_ALREADY_USED;
import static constants.ApiMessages.NOT_ENOUGH_DATA_FOR_CREATE;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierCreateTest extends RestAssuredConfig {

    private final CourierClient courierClient = new CourierClient();
    private Integer courierId;

    @After
    public void tearDown() {
        if (courierId != null) {
            courierClient.delete(courierId);
        }
    }

    @Test
    public void courierCanBeCreated() {
        Courier courier = CourierGenerator.getRandomCourier();

        courierClient.create(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));

        courierId = courierClient.login(CourierCredentials.from(courier))
                .then()
                .statusCode(200)
                .body("id", notNullValue())
                .extract()
                .path("id");
    }

    @Test
    public void cannotCreateDuplicateCourier() {
        Courier courier = CourierGenerator.getRandomCourier();

        courierClient.create(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));

        courierId = courierClient.login(CourierCredentials.from(courier))
                .then()
                .statusCode(200)
                .body("id", notNullValue())
                .extract()
                .path("id");

        courierClient.create(courier)
                .then()
                .statusCode(409)
                .body("message", equalTo(LOGIN_ALREADY_USED));
    }

    @Test
    public void cannotCreateCourierWithoutLogin() {
        String body = "{ \"password\": \"1234\", \"firstName\": \"saske\" }";

        courierClient.createWithRawBody(body)
                .then()
                .statusCode(400)
                .body("message", equalTo(NOT_ENOUGH_DATA_FOR_CREATE));
    }

    @Test
    public void cannotCreateCourierWithoutPassword() {
        String login = "ninja_" + System.currentTimeMillis();
        String body = "{ \"login\": \"" + login + "\", \"firstName\": \"saske\" }";

        courierClient.createWithRawBody(body)
                .then()
                .statusCode(400)
                .body("message", equalTo(NOT_ENOUGH_DATA_FOR_CREATE));
    }
}