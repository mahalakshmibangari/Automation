package com.qentelli.FinalAssessment.api;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import com.qentelli.FinalAssessment.utils.ExcelReader;

public class AuthAPI extends BaseAPI {

    public static String token;

    public static Response loginAPI() {

        setupAPI();

        try {

            // Read login data from Excel

            String[] loginData =

                    ExcelReader.getTestData(

                    "src/main/resources/testdata/APILoginData.xlsx",

                    "Sheet1",

                    1);


            String email =

                    loginData[0]
                    .trim();

            String password =

                    loginData[1]
                    .trim();


            System.out.println(
                    "Email : "
                    + email);

            System.out.println(
                    "Password : "
                    + password);


            String payload =

                    "{\n" +

                    "\"email\":\""
                    + email +

                    "\",\n" +

                    "\"password\":\""
                    + password +

                    "\"\n" +

                    "}";


            Response response =

                    given()

                    .header(
                            "x-api-key",
                            "free_user_3DgSVNsmiUlTH4VxzuMD2rtCOCK")

                    .contentType(
                            ContentType.JSON)

                    .body(
                            payload)

                    .when()

                    .post(
                            "/login")

                    .then()

                    .extract()

                    .response();


            System.out.println(
                    "API Response:\n"
                    + response.asPrettyString());


            if(response.statusCode()==200){

                token =

                        response.jsonPath()
                        .getString(
                                "token");

                System.out.println(
                        "Generated Token : "
                        + token);
            }

            return response;

        }

        catch(Exception e){

            throw new RuntimeException(

                    "API Login failed : "
                    + e.getMessage());
        }
    }
}