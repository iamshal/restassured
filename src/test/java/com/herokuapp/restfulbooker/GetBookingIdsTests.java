package com.herokuapp.restfulbooker;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.empty;

public class GetBookingIdsTests extends BaseTest {

	@Test
	public void getBookingIdsWithoutFilterTest() {
		given()
			.spec(spec)
		.when()
			.get("/booking")
		.then()
			.statusCode(200)
			.body("bookingid", not(empty()));
	}

	@Test
	public void getBookingIdsWithFilterTest() {
		spec.queryParam("firstname", "Jim");
		spec.queryParam("lastname", "Smith");
		given()
			.spec(spec)
		.when()
			.get("/booking")
		.then()
			.statusCode(200)
			.body("bookingid", not(empty()));
	}
}