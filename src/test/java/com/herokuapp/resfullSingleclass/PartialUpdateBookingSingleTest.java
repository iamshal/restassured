package com.herokuapp.resfullSingleclass;

import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PartialUpdateBookingSingleTest {
    @Test
    public void partialUpdateBookingTest() {
        // Create booking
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
        int bookingid = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType(ContentType.JSON)
                .body(body.toString())
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract().jsonPath().getInt("bookingid");

        // Partial update
        JSONObject updateBody = new JSONObject();
        updateBody.put("firstname", "Olga");
        JSONObject updateDates = new JSONObject();
        updateDates.put("checkin", "2020-04-25");
        updateDates.put("checkout", "2020-04-27");
        updateBody.put("bookingdates", updateDates);
        given()
                .baseUri("https://restful-booker.herokuapp.com")
                .auth().preemptive().basic("admin", "password123")
                .contentType(ContentType.JSON)
                .body(updateBody.toString())
                .when()
                .patch("/booking/" + bookingid)
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Olga"))
                .body("lastname", equalTo("Shyshkin"))
                .body("bookingdates.checkin", equalTo("2020-04-25"))
                .body("bookingdates.checkout", equalTo("2020-04-27"));
    }
}