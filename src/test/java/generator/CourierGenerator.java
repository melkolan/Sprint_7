package generator;

import com.github.javafaker.Faker;
import model.Courier;

public class CourierGenerator {

    private static final Faker FAKER = new Faker();

    public static Courier getRandomCourier() {
        String unique = String.valueOf(System.currentTimeMillis());

        return new Courier(
                "courier_" + FAKER.name().username() + "_" + unique,
                "pass_" + unique,
                FAKER.name().firstName()
        );
    }
}
