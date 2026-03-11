package client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.Order;

import static io.restassured.RestAssured.given;

public class OrderClient {

    private static final String ORDER_PATH = "/api/v1/orders";
    private static final String CANCEL_ORDER_PATH = "/api/v1/orders/cancel";

    @Step("Создать заказ")
    public Response create(Order order) {
        return given()
                .header("Content-type", "application/json")
                .body(order)
                .post(ORDER_PATH);
    }

    @Step("Получить список заказов")
    public Response getList() {
        return given()
                .get(ORDER_PATH);
    }

    @Step("Получить список заказов по courierId = {courierId}")
    public Response getListByCourierId(int courierId) {
        return given()
                .queryParam("courierId", courierId)
                .get(ORDER_PATH);
    }

    @Step("Отменить заказ по track = {track}")
    public Response cancel(int track) {
        return given()
                .queryParam("track", track)
                .put(CANCEL_ORDER_PATH);
    }
}