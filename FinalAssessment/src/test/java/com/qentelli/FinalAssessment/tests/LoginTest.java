package com.qentelli.FinalAssessment.tests;

import org.testng.Assert;

import org.testng.annotations.Listeners;

import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;

import com.qentelli.FinalAssessment.base.BaseTest;

import com.qentelli.FinalAssessment.factory.DriverFactory;

import com.qentelli.FinalAssessment.listeners.TestListener;

import com.qentelli.FinalAssessment.pages.LoginPage;

import com.qentelli.FinalAssessment.utils.WaitUtils;

import com.qentelli.FinalAssessment.utils.CsvReader;

@Listeners(TestListener.class)

public class LoginTest extends BaseTest {

    Logger logger =

            LogManager.getLogger(
                    LoginTest.class);

    @Test
    public void validLoginTest() {

        logger.info("Executing Valid Login Test");

        try {

            // Get latest registered credentials
            String[] loginData =
                    CsvReader.getLatestCredentials(
                            "src/main/resources/testdata/generatedUsers.csv");

            Assert.assertNotNull(
                    loginData,
                    "Generated user credentials not found");

            String username = loginData[0];
            String password = loginData[1];

            logger.info(
                    "Logging in with latest registered username: "
                    + username);

            LoginPage loginPage =
                    new LoginPage(
                            DriverFactory.getDriver());

            loginPage.login(
                    username,
                    password);

            WaitUtils waitUtils =
                    new WaitUtils(
                            DriverFactory.getDriver());

            waitUtils.waitForUrlContains(
                    "overview");

            String currentUrl =
                    DriverFactory.getDriver()
                                 .getCurrentUrl();

            logger.info(
                    "Current URL : " + currentUrl);

            Assert.assertTrue(
                    currentUrl.contains("overview"),
                    "Valid Login Failed");

            logger.info(
                    "Valid login successful");

        } catch(Exception e) {

            logger.error(
                    "Valid login test failed: "
                    + e.getMessage());

            throw new RuntimeException(e);
        }
    }

    
}