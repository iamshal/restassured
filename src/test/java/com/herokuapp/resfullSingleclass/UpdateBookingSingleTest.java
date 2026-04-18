package com.herokuapp.resfullSingleclass;

import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UpdateBookingSingleTest {
    @Test
    public void updateBookingTest() {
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

        // Update booking
        JSONObject updateBody = new JSONObject();
        updateBody.put("firstname", "Olga");
        updateBody.put("lastname", "Shyshkin");
        updateBody.put("totalprice", 125);
        updateBody.put("depositpaid", true);
        JSONObject updateDates = new JSONObject();
        updateDates.put("checkin", "2020-03-25");
        updateDates.put("checkout", "2020-03-27");
        updateBody.put("bookingdates", updateDates);
        updateBody.put("additionalneeds", "Baby crib");
        given()
                .baseUri("https://restful-booker.herokuapp.com")
                .auth().preemptive().basic("admin", "password123")
                .contentType(ContentType.JSON)
                .body(updateBody.toString())
                .when()
                .put("/booking/" + bookingid)
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Olga"))
                .body("lastname", equalTo("Shyshkin"))
                .body("totalprice", equalTo(125))
                .body("depositpaid", equalTo(true))
                .body("bookingdates.checkin", equalTo("2020-03-25"))
                .body("bookingdates.checkout", equalTo("2020-03-27"))
                .body("additionalneeds", equalTo("Baby crib"));
    }
}