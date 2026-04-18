package com.herokuapp.singlepojo;

import com.herokuapp.restfulbooker.Booking;
import com.herokuapp.restfulbooker.Bookingdates;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class BearerTokenFlowTest {
    @Test
    public void bearerTokenCreateAndDeleteBooking() {
        // Obtain token (example endpoint from the project)
        String token = given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType(ContentType.JSON)
            .body("{\"username\":\"admin\",\"password\":\"password123\"}")
        .when()
            .post("/auth")
        .then()
            .statusCode(200)
            .extract().jsonPath().getString("token");

        // Build booking POJO
        Bookingdates dates = new Bookingdates();
        dates.setCheckin("2020-04-01");
        dates.setCheckout("2020-04-02");
        Booking booking = new Booking();
        booking.setFirstname("Alice");
        booking.setLastname("Example");
        booking.setTotalprice(100);
        booking.setDepositpaid(false);
        booking.setBookingdates(dates);
        booking.setAdditionalneeds("Breakfast");

        // Create booking
        int bookingid = given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType(ContentType.JSON)
            .body(booking)
        .when()
            .post("/booking")
        .then()
            .statusCode(200)
            .extract().jsonPath().getInt("bookingid");

        // Delete booking using Bearer token in Authorization header
        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .header("Authorization", "Bearer " + token)
        .when()
            .delete("/booking/" + bookingid)
        .then()
            .statusCode(201);
    }

    // New example: obtain a bearer token using OAuth2 client_credentials (client_id + client_secret)
    @Test
    public void bearerTokenWithClientCredentials() {
        // Replace the baseUri and client credentials with your auth server values
        String token = given()
            .baseUri("https://auth.example.com")
            .contentType(ContentType.URLENC)
            .formParam("grant_type", "client_credentials")
            .formParam("client_id", "your-client-id")
            .formParam("client_secret", "your-client-secret")
        .when()
            .post("/oauth2/token")
        .then()
            .statusCode(200)
            .extract().jsonPath().getString("access_token");

        // Use the token: two common approaches shown below

        // 1) Using Authorization header directly
        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .header("Authorization", "Bearer " + token)
        .when()
            .get("/booking")
        .then()
            .statusCode(200);

        // 2) Using RestAssured's oauth2 helper (equivalent to setting the Authorization header)
        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .auth().oauth2(token)
        .when()
            .get("/booking")
        .then()
            .statusCode(200);
    }
}