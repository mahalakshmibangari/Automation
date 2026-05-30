package com.qentelli.FinalAssessment.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.qentelli.FinalAssessment.factory.DriverFactory;
import com.qentelli.FinalAssessment.utils.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseTest {

    protected static Logger logger = 
            LogManager.getLogger(BaseTest.class);

    @BeforeMethod
    public void setup() {

        DriverFactory.initializeBrowser();

        String baseURL = ConfigReader.getProperties()
                .getProperty("baseURL", 
                    "https://parabank.parasoft.com/parabank/index.htm");

        logger.info("Launching browser with URL: " + baseURL);

        DriverFactory.getDriver().get(baseURL);
    }

    @AfterMethod
    public void tearDown() {

        logger.info("Closing browser");

        DriverFactory.quitBrowser();
    }
}