package com.herokuapp.resfullSingleclass;

import io.restassured.http.Header;
import io.restassured.http.Cookie;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class HealthCheckSingleTest {
    @Test
    public void healthCheckTest() {
        given()
            .baseUri("https://restful-booker.herokuapp.com")
        .when()
            .get("/ping")
        .then()
            .statusCode(201);
    }

    @Test
    public void headersAndCookiesTest() {
        Header someHeader = new Header("some_name", "Some_value");
        Cookie someCookie = new Cookie.Builder("some cookie", "some cookie value").build();
        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .header(someHeader)
            .cookie(someCookie)
            .cookie("Test cookie name", "Test cookie value")
            .header("Test header name", "Test header Value")
            .log().all()
        .when()
            .get("/ping")
        .then()
            .statusCode(201);
    }
}