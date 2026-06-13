package com.example.languagelearning.utils;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public final class Requests {

    private Requests() {
    }

    public static Response get(
            RequestSpecification specification,
            String path,
            int expectedStatusCode) {

        return executeRequest(
                specification,
                RequestType.GET,
                path,
                null,
                expectedStatusCode
        );
    }

    public static <T> T get(
            RequestSpecification specification,
            String path,
            int expectedStatusCode,
            Class<T> responseClass) {

        return get(
                specification,
                path,
                expectedStatusCode
        ).as(responseClass);
    }

    public static Response post(
            RequestSpecification specification,
            String path,
            Object body,
            int expectedStatusCode) {

        return executeRequest(
                specification,
                RequestType.POST,
                path,
                body,
                expectedStatusCode
        );
    }

    public static <T> T post(
            RequestSpecification specification,
            String path,
            Object body,
            int expectedStatusCode,
            Class<T> responseClass) {

        return post(
                specification,
                path,
                body,
                expectedStatusCode
        ).as(responseClass);
    }

    public static Response put(
            RequestSpecification specification,
            String path,
            Object body,
            int expectedStatusCode) {

        return executeRequest(
                specification,
                RequestType.PUT,
                path,
                body,
                expectedStatusCode
        );
    }

    public static <T> T put(
            RequestSpecification specification,
            String path,
            Object body,
            int expectedStatusCode,
            Class<T> responseClass) {

        return put(
                specification,
                path,
                body,
                expectedStatusCode
        ).as(responseClass);
    }

    public static Response patch(
            RequestSpecification specification,
            String path,
            Object body,
            int expectedStatusCode) {

        return executeRequest(
                specification,
                RequestType.PATCH,
                path,
                body,
                expectedStatusCode
        );
    }

    public static <T> T patch(
            RequestSpecification specification,
            String path,
            Object body,
            int expectedStatusCode,
            Class<T> responseClass) {

        return patch(
                specification,
                path,
                body,
                expectedStatusCode
        ).as(responseClass);
    }

    public static Response delete(
            RequestSpecification specification,
            String path,
            int expectedStatusCode) {

        return executeRequest(
                specification,
                RequestType.DELETE,
                path,
                null,
                expectedStatusCode
        );
    }

    public static <T> T delete(
            RequestSpecification specification,
            String path,
            int expectedStatusCode,
            Class<T> responseClass) {

        return delete(
                specification,
                path,
                expectedStatusCode
        ).as(responseClass);
    }

    private static Response executeRequest(
            RequestSpecification specification,
            RequestType requestType,
            String path,
            Object body,
            int expectedStatusCode) {

        RequestSpecification request = specification;

        if (body != null) {
            request = request.body(body);
        }

        Response response = switch (requestType) {

            case GET -> request
                    .when()
                    .get(path);

            case POST -> request
                    .when()
                    .post(path);

            case PUT -> request
                    .when()
                    .put(path);

            case PATCH -> request
                    .when()
                    .patch(path);

            case DELETE -> request
                    .when()
                    .delete(path);
        };

        response.then()
                .statusCode(expectedStatusCode)
                .log().all();

        return response;
    }

    private enum RequestType {
        GET,
        POST,
        PUT,
        PATCH,
        DELETE
    }
}