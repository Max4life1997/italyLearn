package com.example.languagelearning.tests;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeEach;

import static io.restassured.http.ContentType.JSON;

public class BaseApiTest {

    protected RequestSpecification requestSpecification;

    @BeforeEach
    void baseSetUp() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 8080;

        requestSpecification = RestAssured
                .given()
                .contentType(JSON)
                .accept(JSON)
                .log().all();
    }
}