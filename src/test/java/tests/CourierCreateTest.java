package tests;

import client.CourierClient;
import generator.CourierGenerator;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.Courier;
import model.CourierCredentials;
import org.junit.After;
import org.junit.Test;
import utils.RestAssuredConfig;

import java.util.HashMap;
import java.util.Map;

import static constants.ApiMessages.LOGIN_ALREADY_USED;
import static constants.ApiMessages.NOT_ENOUGH_DATA_FOR_CREATE;
import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static org.apache.http.HttpStatus.SC_CONFLICT;
import static org.apache.http.HttpStatus.SC_CREATED;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierCreateTest extends RestAssuredConfig {

    private final CourierClient courierClient = new CourierClient();
    private Courier courier;

    @After
    public void tearDown() {
        if (courier != null) {
            Integer courierId = courierClient.login(CourierCredentials.from(courier))
                    .then()
                    .statusCode(SC_OK)
                    .body("id", notNullValue())
                    .extract()
                    .path("id");

            courierClient.delete(courierId);
        }
    }

    @Test
    @DisplayName("Курьера можно создать")
    @Description("Проверка успешного создания курьера")
    public void courierCanBeCreatedTest() {
        courier = CourierGenerator.getRandomCourier();

        courierClient.create(courier)
                .then()
                .statusCode(SC_CREATED)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Нельзя создать двух одинаковых курьеров")
    @Description("Проверка ошибки при повторном создании курьера с тем же логином")
    public void cannotCreateDuplicateCourierTest() {
        courier = CourierGenerator.getRandomCourier();

        courierClient.create(courier)
                .then()
                .statusCode(SC_CREATED)
                .body("ok", equalTo(true));

        courierClient.create(courier)
                .then()
                .statusCode(SC_CONFLICT)
                .body("message", equalTo(LOGIN_ALREADY_USED));
    }

    @Test
    @DisplayName("Нельзя создать курьера без логина")
    @Description("Проверка ошибки при создании курьера без логина")
    public void cannotCreateCourierWithoutLoginTest() {
        Map<String, Object> body = new HashMap<>();
        body.put("password", "1234");
        body.put("firstName", "saske");

        courierClient.create(body)
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo(NOT_ENOUGH_DATA_FOR_CREATE));
    }

    @Test
    @DisplayName("Нельзя создать курьера без пароля")
    @Description("Проверка ошибки при создании курьера без пароля")
    public void cannotCreateCourierWithoutPasswordTest() {
        Map<String, Object> body = new HashMap<>();
        body.put("login", "ninja_" + System.currentTimeMillis());
        body.put("firstName", "saske");

        courierClient.create(body)
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo(NOT_ENOUGH_DATA_FOR_CREATE));
    }
}