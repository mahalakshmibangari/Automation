package com.qentelli.FinalAssessment.api;
 
import static io.restassured.RestAssured.given;


import com.qentelli.FinalAssessment.utils.RuntimeDataStore;
 
import io.restassured.response.Response;
 
public class FetchDynamicUser extends BaseAPI {
 
    public static Response fetchUsers() {
 
        setupAPI();
 

        if(RuntimeDataStore.currentUserId > 12) {
 
            RuntimeDataStore.currentUserId = 1;

        }
 
        int userId =

                RuntimeDataStore.currentUserId;
 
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
 
        System.out.println(

                "Fetch User API Response : \n"

                        + response.asPrettyString());
 
        // Capture API Runtime Data

        RuntimeDataStore.apiFirstName =
 
                response.jsonPath()

                        .getString(

                                "data.first_name");
 
        RuntimeDataStore.apiLastName =
 
                response.jsonPath()

                        .getString(

                                "data.last_name");
 
        RuntimeDataStore.apiEmail =
 
                response.jsonPath()

                        .getString(

                                "data.email");
 
        RuntimeDataStore.runtimeUsername =
 
                RuntimeDataStore.apiFirstName

                        .toLowerCase()
 
                        + (int)(Math.random() * 1000000);
 
        RuntimeDataStore.runtimePassword =
 
                "Pass"
 
                + (int)(Math.random() * 100000);
 
        System.out.println(

                "API First Name : "

                        + RuntimeDataStore.apiFirstName);
 
        System.out.println(

                "API Last Name : "

                        + RuntimeDataStore.apiLastName);
 
        System.out.println(

                "API Email : "

                        + RuntimeDataStore.apiEmail);
 
        System.out.println(

                "Runtime Username : "

                        + RuntimeDataStore.runtimeUsername);
 
        RuntimeDataStore.currentUserId++;
 
        return response;

    }

}
 