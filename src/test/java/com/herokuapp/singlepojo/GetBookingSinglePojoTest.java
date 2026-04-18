package com.herokuapp.singlepojo;

import com.herokuapp.restfulbooker.Booking;
import com.herokuapp.restfulbooker.Bookingdates;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetBookingSinglePojoTest {
    @Test
    public void getBookingTest() {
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


