package tests;

import client.OrderClient;
import generator.OrderGenerator;
import model.Order;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import utils.RestAssuredConfig;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.notNullValue;

@RunWith(Parameterized.class)
public class OrderCreateTest extends RestAssuredConfig {

    private final OrderClient orderClient = new OrderClient();
    private final List<String> color;

    public OrderCreateTest(List<String> color) {
        this.color = color;
    }

    @Parameterized.Parameters(name = "Цвет: {0}")
    public static Object[][] getColorData() {
        return new Object[][]{
                {Collections.singletonList("BLACK")},
                {Collections.singletonList("GREY")},
                {Arrays.asList("BLACK", "GREY")},
                {Collections.emptyList()}
        };
    }

    @Test
    public void orderCanBeCreatedWithDifferentColors() {
        Order order = OrderGenerator.getOrderWithColor(color);

        orderClient.create(order)
                .then()
                .statusCode(201)
                .body("track", notNullValue());
    }
}
