package com.herokuapp.restfulbooker.NestedPojo;

import java.util.List;

public class ProductResponse {
	private int responseCode;
    private List<Product> products;

    // Getters and Setters
    public int getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(int responseCode) {
        this.responseCode = responseCode;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}



/*
 * https://automationexercise.com/api/productsList
 * ProductResponse response = given()
        .baseUri("https://automationexercise.com")
.when()
        .get("/api/productsList")
.then()  
        .statusCode(200)
        .extract().as(ProductResponse.class);

System.out.println("Response code: " + response.getResponseCode());
System.out.println("First product name: " + response.getProducts().get(0).getName());
System.out.println("User type: " + response.getProducts().get(0).getCategory().getUsertype().getUsertype());

*/
