package com.herokuapp.resfullSingleclass;

import org.testng.annotations.Test;
import java.util.List;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.empty;

public class GetBookingIdsSingleTest {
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