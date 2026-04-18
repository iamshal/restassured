package com.herokuapp.singlepojo;

import com.herokuapp.restfulbooker.Booking;
import com.herokuapp.restfulbooker.Bookingdates;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class TokenAuthTest {
	@Test
	public void tokenAuthDeleteBookingTest() {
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

		String token = given()
			.baseUri("https://restful-booker.herokuapp.com")
			.contentType(ContentType.JSON)
			.body("{\"username\":\"admin\",\"password\":\"password123\"}")
		.when()
			.post("/auth")
		.then()
			.statusCode(200)
			.extract().jsonPath().getString("token");

		given()
			.baseUri("https://restful-booker.herokuapp.com")
			.cookie("token", token)
		.when()
			.delete("/booking/" + bookingid)
		.then()
			.statusCode(201);
	}
}


