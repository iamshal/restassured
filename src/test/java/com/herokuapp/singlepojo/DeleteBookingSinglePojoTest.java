package com.herokuapp.singlepojo;

import com.herokuapp.restfulbooker.Booking;
import com.herokuapp.restfulbooker.Bookingdates;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DeleteBookingSinglePojoTest {
    @Test
    public void deleteBookingTest() {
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
            .auth().preemptive().basic("admin", "password123")
        .when()
            .delete("/booking/" + bookingid)
        .then()
            .statusCode(201);

        given()
            .baseUri("https://restful-booker.herokuapp.com")
        .when()
            .get("/booking/" + bookingid)
        .then()
            .assertThat().body(equalTo("Not Found"));
    }
}


