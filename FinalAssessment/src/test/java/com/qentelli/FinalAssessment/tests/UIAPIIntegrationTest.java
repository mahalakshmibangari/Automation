package com.qentelli.FinalAssessment.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.qentelli.FinalAssessment.api.FetchDynamicUser;
import com.qentelli.FinalAssessment.base.BaseTest;
import com.qentelli.FinalAssessment.factory.DriverFactory;
import com.qentelli.FinalAssessment.listeners.TestListener;

import com.qentelli.FinalAssessment.pages.RegistrationforAPIUI;

import com.qentelli.FinalAssessment.utils.CsvReader;
import com.qentelli.FinalAssessment.utils.DateUtils;
import com.qentelli.FinalAssessment.utils.RuntimeDataStore;

import io.restassured.response.Response;

@Listeners(TestListener.class)

public class UIAPIIntegrationTest extends BaseTest {

    private static final Logger logger =
            LogManager.getLogger(
                    UIAPIIntegrationTest.class);

    @Test

    public void verifyUIAndAPIIntegrationWorkflow() {

        logger.info(
                "Starting UI + API + CSV Test");

        RuntimeDataStore.runtimeTimestamp =
                DateUtils.getCurrentTimestamp();

        /*
         * API Call
         */

        Response response =
                FetchDynamicUser.fetchUsers();

        Assert.assertEquals(
                response.getStatusCode(),
                200);

        /*
         * API Data
         */

        String firstName =
                RuntimeDataStore.apiFirstName;

        String lastName =
                RuntimeDataStore.apiLastName;

        String username =
                RuntimeDataStore.runtimeUsername;

        String password =
                RuntimeDataStore.runtimePassword;

        /*
         * CSV Data
         */

        String csvPath =
                "src/main/resources/testdata/registrationData.csv";

        String[] registrationData =
                CsvReader.getRegistrationData(
                        csvPath,
                        1);

        String address =
                registrationData[0];

        String city =
                registrationData[1];

        String state =
                registrationData[2];

        String zip =
                registrationData[3];

        String phone =
                registrationData[4];

        String ssn =
                registrationData[5];

        /*
         * Registration
         */

        RegistrationforAPIUI page =
                new RegistrationforAPIUI(
                        DriverFactory.getDriver());

        page.navigateToRegistrationPage();

        page.registerCustomer(
                firstName,
                lastName,
                address,
                city,
                state,
                zip,
                phone,
                ssn,
                username,
                password);

        /*
         * Validation
         */

        Assert.assertTrue(
                page.getSuccessMessage()
                        .contains("Welcome"));

        logger.info(
                "Registration Successful");

        Assert.assertTrue(
                DriverFactory.getDriver()
                        .getPageSource()
                        .contains("Log Out"));

        logger.info(
                "User Automatically Logged In");

        logger.info(
                "UI + API + CSV Integration Successful");
    }
}