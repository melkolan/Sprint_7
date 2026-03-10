package tests;

import client.CourierClient;
import generator.CourierGenerator;
import model.Courier;
import model.CourierCredentials;
import org.junit.After;
import org.junit.Test;
import utils.RestAssuredConfig;

import static constants.ApiMessages.ACCOUNT_NOT_FOUND;
import static constants.ApiMessages.NOT_ENOUGH_DATA_FOR_LOGIN;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierLoginTest extends RestAssuredConfig {

    private final CourierClient courierClient = new CourierClient();
    private Integer courierId;

    @After
    public void tearDown() {
        if (courierId != null) {
            courierClient.delete(courierId);
        }
    }

    @Test
    public void courierCanLogin() {
        Courier courier = createTestCourier();

        courierClient.login(CourierCredentials.from(courier))
                .then()
                .statusCode(200)
                .body("id", notNullValue());
    }

    @Test
    public void cannotLoginWithoutLogin() {
        Courier courier = createTestCourier();
        String body = "{ \"password\": \"" + courier.getPassword() + "\" }";

        courierClient.loginWithRawBody(body)
                .then()
                .statusCode(400)
                .body("message", equalTo(NOT_ENOUGH_DATA_FOR_LOGIN));
    }

    @Test
    public void cannotLoginWithEmptyPassword() {
        Courier courier = createTestCourier();

        CourierCredentials credentials = new CourierCredentials(
                courier.getLogin(),
                ""
        );

        courierClient.login(credentials)
                .then()
                .statusCode(400)
                .body("message", equalTo(NOT_ENOUGH_DATA_FOR_LOGIN));
    }

    @Test
    public void cannotLoginWithWrongLogin() {
        Courier courier = createTestCourier();

        CourierCredentials credentials = new CourierCredentials(
                "wrong_" + courier.getLogin(),
                courier.getPassword()
        );

        courierClient.login(credentials)
                .then()
                .statusCode(404)
                .body("message", equalTo(ACCOUNT_NOT_FOUND));
    }

    @Test
    public void cannotLoginWithWrongPassword() {
        Courier courier = createTestCourier();

        CourierCredentials credentials = new CourierCredentials(
                courier.getLogin(),
                "wrong_password"
        );

        courierClient.login(credentials)
                .then()
                .statusCode(404)
                .body("message", equalTo(ACCOUNT_NOT_FOUND));
    }

    @Test
    public void cannotLoginAsNonExistentCourier() {
        CourierCredentials credentials = new CourierCredentials(
                "not_exist_" + System.currentTimeMillis(),
                "1234"
        );

        courierClient.login(credentials)
                .then()
                .statusCode(404)
                .body("message", equalTo(ACCOUNT_NOT_FOUND));
    }

    private Courier createTestCourier() {
        Courier courier = CourierGenerator.getRandomCourier();

        courierClient.create(courier)
                .then()
                .statusCode(201);

        courierId = courierClient.login(CourierCredentials.from(courier))
                .then()
                .statusCode(200)
                .extract()
                .path("id");

        return courier;
    }
}