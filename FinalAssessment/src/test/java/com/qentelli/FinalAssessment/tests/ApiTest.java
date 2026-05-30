package com.qentelli.FinalAssessment.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;

import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;

import io.restassured.response.Response;

import com.qentelli.FinalAssessment.api.AuthAPI;

import com.qentelli.FinalAssessment.api.UserAPI;

import com.qentelli.FinalAssessment.api.FetchUserAPI;

import com.qentelli.FinalAssessment.listeners.TestListener;

@Listeners(TestListener.class)

public class ApiTest {

    Logger logger =

            LogManager.getLogger(
                    ApiTest.class);

    @Test(priority = 1)

    public void loginApiTest() {

        logger.info(
                "Executing Login API Test");

        Response response =

                AuthAPI.loginAPI();

        System.out.println("Login API Response : "+ response.asPrettyString());

        Assert.assertEquals(

                response.statusCode(),

                200);

        

        Assert.assertNotNull(
                AuthAPI.token);


        Assert.assertTrue(

                response.asPrettyString()

                .contains("token"));

  
        Assert.assertTrue(

                response.getTime()

                < 3000);

        logger.info(
                "Generated Token : "
                + AuthAPI.token);

        logger.info("Login API Test passed");
    }

    @Test(priority = 2)

    public void createUserTest() {

        logger.info(
                "Executing Create User API Test");

        Response response =

                UserAPI.createUser();

        System.out.println(
                "Create User API Response : "
                + response.asPrettyString());

        Assert.assertEquals(

                response.statusCode(),

                201);


        Assert.assertNotNull(
                UserAPI.userId);

        logger.info("Generated User ID: " + UserAPI.userId);

 
        Assert.assertTrue(

                response.asPrettyString()

                .contains(
                        UserAPI.runtimeUsername));

        logger.info("Runtime username in response: " + UserAPI.runtimeUsername);


        Assert.assertTrue(

                response.asPrettyString()

                .contains(
                        "Automation Engineer"));

        Assert.assertEquals(

                response.jsonPath()
                .getString("name"),

                UserAPI.runtimeUsername);

        logger.info(
                "Generated User ID : "
                + UserAPI.userId);

        logger.info("Create User API Test passed");
    }

    @Test(priority = 3)

    public void fetchUserTest() {

        logger.info(
                "Executing Fetch User API Test");

        String userId = "2";  

        logger.info("Fetching user with ID: " + userId);

        Response response =

                FetchUserAPI.fetchUser(userId);

        System.out.println(

                "Fetch User API Response : "

                + response.asPrettyString());

        Assert.assertEquals(

                response.statusCode(),

                200,
                
                "Fetch user should return 200 status");

        logger.info("Response status code: 200");


        String responseBody = response.asPrettyString();
        
        Assert.assertTrue(
                responseBody.length() > 10,
                "Response should contain user data");
        
        logger.info("Response body length: " + responseBody.length());

        long responseTime = response.getTime();

        Assert.assertTrue(

                responseTime < 3000,

                "Response time should be less than 3 seconds");

        logger.info("Response time: " + responseTime + "ms");

        logger.info(
                "Fetch User API Successful");

        logger.info("Fetch User API Test passed");
    }
}