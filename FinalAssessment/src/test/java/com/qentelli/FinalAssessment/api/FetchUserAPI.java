package com.qentelli.FinalAssessment.api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;

public class FetchUserAPI extends BaseAPI {

    static Logger logger = LogManager.getLogger(FetchUserAPI.class);

    public static Response fetchUser(String userId) {

        logger.info("Fetching user with ID: " + userId);

        setupAPI();

        Response response =

                given()

                .header(
                        "x-api-key",
"free_user_3DgSVNsmiUlTH4VxzuMD2rtCOCK")

                .when()

                .get("/users/" + userId)

                .then()

                .extract()

                .response();

        logger.info("Fetch user API response time: " + response.getTime() + "ms");
        
        logger.info("Fetch user API response: " + response.asPrettyString());

        return response;
    }

    // Backward compatibility method with default user ID
    public static Response fetchUser() {

        logger.info("Fetching default user with ID: 2");

        return fetchUser("2");
    }
}