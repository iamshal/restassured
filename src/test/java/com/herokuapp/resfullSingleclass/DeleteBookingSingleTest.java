package com.herokuapp.resfullSingleclass;

import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DeleteBookingSingleTest {
    @Test
    public void deleteBookingTest() {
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

        // Delete booking
        given()
                .baseUri("https://restful-booker.herokuapp.com")
                .auth().preemptive().basic("admin", "password123")
        .when()
                .delete("/booking/" + bookingid)
        .then()
                .statusCode(201);

        // Verify deletion
        given()
                .baseUri("https://restful-booker.herokuapp.com")
        .when()
                .get("/booking/" + bookingid)
        .then()
                .assertThat().body(equalTo("Not Found"));
    }
}