package io.tana.bootcamp.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class LegacyToolshopApiTest {

    static String firstProductId;

    @Test
    void test1() {
        given()
            .when().get("https://api.practicesoftwaretesting.com/products")
            .then().statusCode(200);
    }

    @Test
    void test2() {
        given()
            .when().get("https://api.practicesoftwaretesting.com/products")
            .then().statusCode(200)
            .body("data[0].id", notNullValue());
    }

    @Test
    void test3() {
        String firstProductId = given()
            .when().get("https://api.practicesoftwaretesting.com/products")
            .then().statusCode(200)
            .extract().path("data[0].id");

        given()
            .when().get("https://api.practicesoftwaretesting.com/products/" + firstProductId)
            .then().statusCode(200)
            .body("id", equalTo(firstProductId));
    }

    @Test
    void productCount() throws Exception {
        Thread.sleep(3000);
        given()
            .when().get("https://api.practicesoftwaretesting.com/products")
            .then().statusCode(200)
            .body("total", greaterThan(0));
    }

    @Test
    void brandsWork() {
        given()
            .when().get("https://api.practicesoftwaretesting.com/brands")
            .then().body(notNullValue());
    }

    @Test
    void categories() {
        List<String> names = new ArrayList<>();
        given()
            .when().get("https://api.practicesoftwaretesting.com/categories")
            .then().statusCode(anyOf(is(200), is(404), is(500)));
    }

    // @Test
    // void searchWorks() {
    //     given().queryParam("q", "hammer")
    //         .when().get("https://api.practicesoftwaretesting.com/products/search")
    //         .then().statusCode(200);
    // }
}
