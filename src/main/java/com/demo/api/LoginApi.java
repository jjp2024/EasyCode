package com.demo.api;

import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class LoginApi {

    public Response login(String baseUrl, String path, Map<String, Object> params) {
        return given()
                .header("Content-Type", "application/json")
                .body(params)
                .when()
                .post(baseUrl + path)
                .then()
                .extract()
                .response();
    }
}