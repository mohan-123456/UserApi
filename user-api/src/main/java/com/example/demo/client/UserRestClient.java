package com.example.demo.client;

import com.example.demo.model.User;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserRestClient {

    private static final String BASE_URL = "http://localhost:8080/users";

    public static void main(String[] args) {
        // CREATE
        User user = new User(null, "Client User", "client@example.com");
        Response postResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(user)
                .post(BASE_URL);
        System.out.println("POST Response: " + postResponse.asString());
        int userId = postResponse.jsonPath().getInt("id");

        // GET All
        Response getResponse = RestAssured.get(BASE_URL);
        System.out.println("GET All Users: " + getResponse.asString());

        // GET by ID
        Response getByIdResponse = RestAssured.get(BASE_URL + "/" + userId);
        System.out.println("GET by ID: " + getByIdResponse.asString());

        // UPDATE
        User updatedUser = new User(null, "Updated Client User", "updated@example.com");
        Response putResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(updatedUser)
                .put(BASE_URL + "/" + userId);
        System.out.println("PUT Response: " + putResponse.asString());

        // DELETE
        Response deleteResponse = RestAssured.delete(BASE_URL + "/" + userId);
        System.out.println("DELETE Status: " + deleteResponse.statusCode());
    }
}
