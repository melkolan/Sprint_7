package tests;

import client.OrderClient;
import org.junit.Test;
import utils.RestAssuredConfig;

import static org.hamcrest.Matchers.notNullValue;

public class OrderListTest extends RestAssuredConfig {

    private final OrderClient orderClient = new OrderClient();

    @Test
    public void orderListIsReturnedInResponseBody() {
        orderClient.getList()
                .then()
                .statusCode(200)
                .body("orders", notNullValue());
    }
}