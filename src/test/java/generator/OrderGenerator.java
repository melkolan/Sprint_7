package generator;

import model.Order;

import java.util.List;

public class OrderGenerator {

    public static Order getOrderWithColor(List<String> color) {
        return new Order(
                "Naruto",
                "Uchiha",
                "Konoha, 142 apt.",
                4,
                "+7 800 355 35 35",
                5,
                "2026-03-10",
                "Saske, come back to Konoha",
                color
        );
    }
}
