package tests;

import client.OrderClient;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import utils.RestAssuredConfig;

import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.notNullValue;

public class OrderListTest extends RestAssuredConfig {

    private final OrderClient orderClient = new OrderClient();

    @Test
    @DisplayName("В ответе возвращается список заказов")
    @Description("Проверка получения списка заказов")
    public void orderListIsReturnedInResponseBodyTest() {
        orderClient.getList()
                .then()
                .statusCode(SC_OK)
                .body("orders", notNullValue());
    }
}