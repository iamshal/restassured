package com.herokuapp.restfulbooker;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;
import io.restassured.http.Header;
import io.restassured.http.Cookie;

public class HealthCheckTest extends BaseTest {
	
	@Test
	public void healthCheckTest() {
		given()
			.spec(spec)
		.when()
			.get("/ping")
		.then()
			.statusCode(201);
	}
	
	@Test
	public void headersAndCookiesTest() {
		Header someHeader = new Header("some_name", "Some_value");
		spec.header(someHeader);
		Cookie someCookie = new Cookie.Builder("some cookie", "some cookie value").build();
		spec.cookie(someCookie);
		given()
			.spec(spec)
			.cookie("Test cookie name", "Test cookie value")
			.header("Test header name", "Test header Value")
			.log().all()
		.when()
			.get("/ping")
		.then()
			.statusCode(201);
	}
}