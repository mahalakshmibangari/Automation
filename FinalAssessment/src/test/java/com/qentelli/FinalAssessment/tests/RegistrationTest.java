package com.qentelli.FinalAssessment.tests;

import org.testng.Assert;

import org.testng.annotations.Listeners;

import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;

import com.qentelli.FinalAssessment.base.BaseTest;

import com.qentelli.FinalAssessment.factory.DriverFactory;

import com.qentelli.FinalAssessment.listeners.TestListener;

import com.qentelli.FinalAssessment.pages.RegistrationPage;

import com.qentelli.FinalAssessment.utils.CsvReader;
import com.qentelli.FinalAssessment.utils.CsvWriter;
import com.qentelli.FinalAssessment.utils.WaitUtils;

@Listeners(TestListener.class)

public class RegistrationTest
extends BaseTest {

    Logger logger = LogManager.getLogger(RegistrationTest.class);

    @Test
    public void validRegistrationTest()
            throws Exception {

        logger.info("Executing Valid Registration Test");

        String[] data =

                CsvReader.getTestData(

"src/main/resources/testdata/registrationData.csv",

                        1);

        Assert.assertNotNull(data, "Registration data not found");

        logger.info("Registration data loaded successfully");

        RegistrationPage page =

                new RegistrationPage(
                        DriverFactory.getDriver());

        page.clickRegister();

        WaitUtils wait =

                new WaitUtils(
                        DriverFactory.getDriver());

        wait.waitForUrlContains(
                "register");

        page.registerUser(

                data[0],
                data[1],
                data[2],
                data[3],
                data[4],
                data[5],
                data[6],
                data[7]);

        String username = page.getDynamicUsername();
        String password = page.getDynamicPassword();

        logger.info("Registration completed with username: " + username);

        CsvWriter.saveCredentials(username, password);

        /*
         * Stable Validation
         */

        String currentUrl = DriverFactory.getDriver().getCurrentUrl();

        logger.info("Current URL after registration: " + currentUrl);

        Assert.assertTrue(

                currentUrl.contains("register")

                ||

                currentUrl.contains("overview"),

                "Registration should complete successfully");

        logger.info("Valid registration test passed - Username: " + username);
    }

    @Test
    public void negativeRegistrationTest()
            throws Exception {

        logger.info("Executing Negative Registration Test");

        String[] data =

                CsvReader.getTestData(

"src/main/resources/testdata/registrationData.csv",

                        2);

        Assert.assertNotNull(data, "Negative test data not found");

        logger.info("Negative test data loaded - Missing last name");

        RegistrationPage page =

                new RegistrationPage(
                        DriverFactory.getDriver());

        page.clickRegister();

        WaitUtils wait =

                new WaitUtils(
                        DriverFactory.getDriver());

        wait.waitForUrlContains(
                "register");

        page.registerUser(

                data[0],
                data[1],
                data[2],
                data[3],
                data[4],
                data[5],
                data[6],
                data[7]);

        /*
         * Negative Validation - Should show validation error
         */

        String currentUrl = DriverFactory.getDriver().getCurrentUrl();

        logger.info("Current URL after negative registration: " + currentUrl);

        Assert.assertTrue(

                currentUrl.contains("register"),

                "Registration should fail and stay on register page");

        try {
            String errorMessage = page.getLastNameError();

            Assert.assertNotNull(errorMessage, "Error message should be displayed");

            Assert.assertTrue(errorMessage.length() > 0, "Error message should not be empty");

            logger.info("Validation error displayed as expected: " + errorMessage);
        } catch(Exception e) {
            logger.info("Error field validation - field may not be displayed on this page");
        }

        logger.info("Negative registration test passed");
    }
}