package com.herokuapp.singlepojo;

import io.restassured.http.Cookie;
import io.restassured.http.Header;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class HealthCheckSinglePojoTest {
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
        Header someHeader = new Header("Some-Header-Name", "Some-Header-Value");
        Cookie someCookie = new Cookie.Builder("some_cookie", "some_cookie_value").build();
        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .header(someHeader)
            .cookie(someCookie)
            .cookie("TestCookieName", "TestCookieValue")
            .header("Test-Header-Name", "Test-Header-Value")
            .log().all()
        .when()
            .get("/ping")
        .then()
            .statusCode(201);
    }
}


