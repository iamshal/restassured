package com.herokuapp.singlepojo;

import com.herokuapp.restfulbooker.Booking;
import com.herokuapp.restfulbooker.Bookingdates;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class TokenCreateDeleteFlowTest {
	@Test
	public void getTokenCreateAndDeleteBooking() {
		String token = given()
			.baseUri("https://restful-booker.herokuapp.com")
			.auth().preemptive().basic("admin", "password123")
			.contentType(ContentType.JSON)
			.body("{\"username\":\"admin\",\"password\":\"password123\"}")
		.when()
			.post("/auth")
		.then()
			.statusCode(200)
			.extract().jsonPath().getString("token");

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

		int bookingid = given()
			.baseUri("https://restful-booker.herokuapp.com")
			.contentType(ContentType.JSON)
			.body(booking)
		.when()
			.post("/booking")
		.then()
			.statusCode(200)
			.extract().jsonPath().getInt("bookingid");

		given()
			.baseUri("https://restful-booker.herokuapp.com")
			.cookie("token", token)
		.when()
			.delete("/booking/" + bookingid)
		.then()
			.statusCode(201);
	}
}


