package tests;

import client.CourierClient;
import generator.CourierGenerator;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.Courier;
import model.CourierCredentials;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import utils.RestAssuredConfig;

import java.util.HashMap;
import java.util.Map;

import static constants.ApiMessages.ACCOUNT_NOT_FOUND;
import static constants.ApiMessages.NOT_ENOUGH_DATA_FOR_LOGIN;
import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static org.apache.http.HttpStatus.SC_CREATED;
import static org.apache.http.HttpStatus.SC_NOT_FOUND;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierLoginTest extends RestAssuredConfig {

    private final CourierClient courierClient = new CourierClient();
    private Courier courier;
    private Integer courierId;

    @Before
    public void setUp() {
        courier = CourierGenerator.getRandomCourier();

        courierClient.create(courier)
                .then()
                .statusCode(SC_CREATED);

        courierId = courierClient.login(CourierCredentials.from(courier))
                .then()
                .statusCode(SC_OK)
                .body("id", notNullValue())
                .extract()
                .path("id");
    }

    @After
    public void tearDown() {
        if (courierId != null) {
            courierClient.delete(courierId);
        }
    }

    @Test
    @DisplayName("Курьер может авторизоваться")
    @Description("Проверка успешной авторизации курьера")
    public void courierCanLoginTest() {
        courierClient.login(CourierCredentials.from(courier))
                .then()
                .statusCode(SC_OK)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Нельзя авторизоваться без логина")
    @Description("Проверка ошибки при авторизации без логина")
    public void cannotLoginWithoutLoginTest() {
        Map<String, Object> body = new HashMap<>();
        body.put("password", courier.getPassword());

        courierClient.login(body)
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo(NOT_ENOUGH_DATA_FOR_LOGIN));
    }

    @Test
    @DisplayName("Нельзя авторизоваться без пароля")
    @Description("Проверка ошибки при авторизации без пароля")
    public void cannotLoginWithoutPasswordTest() {
        CourierCredentials credentials = new CourierCredentials(
                courier.getLogin(),
                ""
        );

        courierClient.login(credentials)
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo(NOT_ENOUGH_DATA_FOR_LOGIN));
    }

    @Test
    @DisplayName("Нельзя авторизоваться с неверным логином")
    @Description("Проверка ошибки при авторизации с неверным логином")
    public void cannotLoginWithWrongLoginTest() {
        CourierCredentials credentials = new CourierCredentials(
                "wrong_" + courier.getLogin(),
                courier.getPassword()
        );

        courierClient.login(credentials)
                .then()
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo(ACCOUNT_NOT_FOUND));
    }

    @Test
    @DisplayName("Нельзя авторизоваться с неверным паролем")
    @Description("Проверка ошибки при авторизации с неверным паролем")
    public void cannotLoginWithWrongPasswordTest() {
        CourierCredentials credentials = new CourierCredentials(
                courier.getLogin(),
                "wrong_password"
        );

        courierClient.login(credentials)
                .then()
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo(ACCOUNT_NOT_FOUND));
    }

    @Test
    @DisplayName("Нельзя авторизоваться несуществующим курьером")
    @Description("Проверка ошибки при авторизации несуществующего курьера")
    public void cannotLoginAsNonExistentCourierTest() {
        CourierCredentials credentials = new CourierCredentials(
                "not_exist_" + System.currentTimeMillis(),
                "1234"
        );

        courierClient.login(credentials)
                .then()
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo(ACCOUNT_NOT_FOUND));
    }
}