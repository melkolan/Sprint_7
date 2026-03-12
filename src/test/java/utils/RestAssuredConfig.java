package utils;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.BeforeClass;

public class RestAssuredConfig {

    protected static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";

    @BeforeClass
    public static void configureRestAssured() {
        RestAssured.baseURI = BASE_URL;
        RestAssured.filters(new AllureRestAssured());
    }
}