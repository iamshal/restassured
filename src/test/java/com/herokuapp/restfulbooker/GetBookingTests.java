package com.herokuapp.restfulbooker;

import io.restassured.http.Header;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetBookingTests extends BaseTest {

	@Test(enabled = false)
	public void getBookingTest() {
		// Create booking
		int bookingid = createBooking().jsonPath().getInt("bookingid");

		spec.pathParam("bookingId", bookingid);

		given()
			.spec(spec)
		.when()
			.get("/booking/{bookingId}")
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
	
	
	
	@Test
	public void getBookingXMLTest() {
		// Create booking
		int bookingid = createBooking().jsonPath().getInt("bookingid");

		spec.pathParam("bookingId", bookingid);
		Header xml = new Header("Accept", "application/xml");
		spec.header(xml);

		given()
			.spec(spec)
		.when()
			.get("/booking/{bookingId}")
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