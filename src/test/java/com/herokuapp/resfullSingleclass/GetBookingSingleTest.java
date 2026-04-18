package com.herokuapp.resfullSingleclass;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetBookingSingleTest {
    @Test
    public void getBookingTest() {
        // Create booking
        String body = "{\"firstname\":\"Dmitry\",\"lastname\":\"Shyshkin\",\"totalprice\":150,\"depositpaid\":false,\"bookingdates\":{\"checkin\":\"2020-03-25\",\"checkout\":\"2020-03-27\"},\"additionalneeds\":\"Baby crib\"}";
        int bookingid = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType("application/json")
                .body(body)
        .when()
                .post("/booking")
        .then()
                .statusCode(200)
                .extract().jsonPath().getInt("bookingid");

        // Get booking
        given()
                .baseUri("https://restful-booker.herokuapp.com")
        .when()
                .get("/booking/" + bookingid)
        .then()
                .statusCode(200)
                .body("firstname", equalTo("Dmitry"))
                .body("lastname", equalTo("Shyshkin"))
                .body("totalprice", equalTo(150))
                .body("depositpaid", equalTo(false))
                .body("bookingdates.checkin", equalTo("2020-03-25"))
                .body("bookingdates.checkout", equalTo("2020-03-27"))
                .body("additionalneeds", equalTo("Baby crib"));
    }
}