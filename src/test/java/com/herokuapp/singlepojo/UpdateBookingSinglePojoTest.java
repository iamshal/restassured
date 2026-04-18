package com.herokuapp.singlepojo;

import com.herokuapp.restfulbooker.Booking;
import com.herokuapp.restfulbooker.Bookingdates;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UpdateBookingSinglePojoTest {
    @Test
    public void updateBookingTest() {
        Bookingdates dates = new Bookingdates();
        dates.setCheckin("2020-03-25");
        dates.setCheckout("2020-03-27");

        Booking createBody = new Booking();
        createBody.setFirstname("Dmitry");
        createBody.setLastname("Shyshkin");
        createBody.setTotalprice(150);
        createBody.setDepositpaid(false);
        createBody.setBookingdates(dates);
        createBody.setAdditionalneeds("Baby crib");

        int bookingid = given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType(ContentType.JSON)
            .body(createBody)
        .when()
            .post("/booking")
        .then()
            .statusCode(200)
            .extract().jsonPath().getInt("bookingid");

        Bookingdates updateDates = new Bookingdates();
        updateDates.setCheckin("2020-03-25");
        updateDates.setCheckout("2020-03-27");

        Booking updateBody = new Booking();
        updateBody.setFirstname("Olga");
        updateBody.setLastname("Shyshkin");
        updateBody.setTotalprice(125);
        updateBody.setDepositpaid(true);
        updateBody.setBookingdates(updateDates);
        updateBody.setAdditionalneeds("Baby crib");

        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .auth().preemptive().basic("admin", "password123")
            .contentType(ContentType.JSON)
            .body(updateBody)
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


