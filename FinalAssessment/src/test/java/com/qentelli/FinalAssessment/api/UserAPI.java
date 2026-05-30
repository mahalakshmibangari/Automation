package com.qentelli.FinalAssessment.api;

import io.restassured.http.ContentType;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class UserAPI extends BaseAPI {

    public static String userId;

    public static String runtimeUsername;

    public static Response createUser() {

        setupAPI();

        runtimeUsername =

                "chakri";

        String payload =

                "{\n" +

                "\"name\":\""

                + runtimeUsername +

                "\",\n" +

                "\"job\":\"Automation Engineer\"\n" +

                "}";

        Response response =

                given()

                .header(
                        "x-api-key",
"free_user_3DgSVNsmiUlTH4VxzuMD2rtCOCK")

                .contentType(
                        ContentType.JSON)

                .body(payload)

                .when()

                .post("/users")

                .then()

                .extract()

                .response();

        userId =

                response.jsonPath()
                .getString("id");

        System.out.println(
                "Generated User ID : "
                + userId);

        return response;
    }
}