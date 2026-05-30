package com.qentelli.FinalAssessment.api;

import io.restassured.RestAssured;

public class BaseAPI {

    public static void setupAPI() {

        RestAssured.baseURI =

                "https://reqres.in/api";
    }
}