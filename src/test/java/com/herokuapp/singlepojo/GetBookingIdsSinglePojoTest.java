package com.herokuapp.singlepojo;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.not;

public class GetBookingIdsSinglePojoTest {
    @Test
    public void getBookingIdsWithoutFilterTest() {
        given()
            .baseUri("https://restful-booker.herokuapp.com")
        .when()
            .get("/booking")
        .then()
            .statusCode(200)
            .body("bookingid", not(empty()));
    }
}


