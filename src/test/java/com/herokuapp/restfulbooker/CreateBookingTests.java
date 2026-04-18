package com.herokuapp.restfulbooker;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.http.ContentType;

public class CreateBookingTests extends BaseTest {

	@Test
	public void createBookingTest() {
		createBooking()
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

	@Test
	public void createBookingWithPOJOTest() {
		Bookingdates bookingdates = new Bookingdates();
		bookingdates.setCheckin("2020-03-25");
		bookingdates.setCheckout("2020-03-27");
		Booking booking = new Booking();
		booking.setFirstname("Olga");
		booking.setLastname("Shyshkin");
		booking.setTotalprice(200);
		booking.setDepositpaid(false);
		booking.setBookingdates(bookingdates);
		booking.setAdditionalneeds("Baby crib");
		given()
			.spec(spec)
			.contentType(ContentType.JSON)
			.body(booking)
		.when()
			.post("/booking")
		.then()
			.statusCode(200)
			.body("booking.firstname", equalTo("Olga"))
			.body("booking.lastname", equalTo("Shyshkin"))
			.body("booking.totalprice", equalTo(200))
			.body("booking.depositpaid", equalTo(false))
			.body("booking.bookingdates.checkin", equalTo("2020-03-25"))
			.body("booking.bookingdates.checkout", equalTo("2020-03-27"))
			.body("booking.additionalneeds", equalTo("Baby crib"));
	}
}