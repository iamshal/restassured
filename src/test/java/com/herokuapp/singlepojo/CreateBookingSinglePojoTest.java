package com.herokuapp.singlepojo;

import com.herokuapp.restfulbooker.Booking;
import com.herokuapp.restfulbooker.Bookingdates;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateBookingSinglePojoTest {
    @Test
    public void createBookingTest() {
        Bookingdates dates = new Bookingdates();
        dates.setCheckin("2020-03-25");
        dates.setCheckout("2020-03-27");

        Booking booking = new Booking();
        booking.setFirstname("Dmitry");
        booking.setLastname("Shyshkin");
        booking.setTotalprice(150);
        booking.setDepositpaid(false);
        booking.setBookingdates(dates);
        booking.setAdditionalneeds("Baby crib");

        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType(ContentType.JSON)
            .body(booking)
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
            .body("booking.additionalneeds", equalTo("Baby crib"));
    }
}


