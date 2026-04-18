package com.herokuapp.resfullSingleclass;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateBookingSingleTest {
    @Test
    public void createBookingTest() {
        JSONObject bookingDates = new JSONObject();
        bookingDates.put("checkin", "2020-03-25");
        bookingDates.put("checkout", "2020-03-27");

        JSONObject body = new JSONObject();
        body.put("firstname", "Dmitry");
        body.put("lastname", "Shyshkin");
        body.put("totalprice", 150);
        body.put("depositpaid", false);
        body.put("bookingdates", bookingDates);
        body.put("additionalneeds", "Baby crib");

        Response response = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType(ContentType.JSON)
                .body(body.toString())
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .body("booking.firstname", equalTo("Dmitry"))
                .body("booking.lastname", equalTo("Shyshkin"))
                .body("booking.totalprice", equalTo(150))
                .body("booking.depositpaid", equalTo(false))
                .body("booking.bookingdates.checkin", equalTo("2020-03-25"))
                .body("booking.bookingdates.checkout", equalTo("2020-03-27"))
                .body("booking.additionalneeds", equalTo("Baby crib"))
                .extract().response();
        response.prettyPrint();
    }
}