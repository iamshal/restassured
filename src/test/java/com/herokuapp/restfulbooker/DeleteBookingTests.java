package com.herokuapp.restfulbooker;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DeleteBookingTests extends BaseTest {

	@Test
	public void deleteBookingTest() {
		// Create booking
		int bookingid = createBooking().jsonPath().getInt("bookingid");

		// Delete booking
		given()
			.spec(spec)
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
			.body(equalTo("Not Found"));
	}
}