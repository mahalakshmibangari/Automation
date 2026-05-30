package com.qentelli.FinalAssessment.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.qentelli.FinalAssessment.base.BaseTest;
import com.qentelli.FinalAssessment.factory.DriverFactory;
import com.qentelli.FinalAssessment.listeners.TestListener;
import com.qentelli.FinalAssessment.pages.AccountServicePage;
import com.qentelli.FinalAssessment.utils.CsvReader;
import com.qentelli.FinalAssessment.utils.WaitUtils;

import java.text.SimpleDateFormat;
import java.util.Date;

@Listeners(TestListener.class)

public class AccountServiceTest extends BaseTest {

    Logger logger =
            LogManager.getLogger(
                    AccountServiceTest.class);

    @Test
    public void transferFundsTest() {

        logger.info(
                "Executing Transfer Funds Test");

        try {

            // Latest generated user
            String[] loginData =
                    CsvReader.getLatestCredentials(
                    "src/main/resources/testdata/generatedUsers.csv");

            Assert.assertNotNull(
                    loginData,
                    "Generated user not found");

            String username =
                    loginData[0];

            String password =
                    loginData[1];

            logger.info(
                    "Latest generated user: "
                    + username);


            // Transfer data from CSV

            String[] transferData =
                    CsvReader.getTestData(
                    "src/main/resources/testdata/transferData.csv",
                    1);

            Assert.assertNotNull(
                    transferData);

            String transferAmount =
                    transferData[0];

            String transferDescription =
                    transferData[1];


            AccountServicePage page =
                    new AccountServicePage(
                            DriverFactory.getDriver());

            page.login(
                    username,
                    password);

            WaitUtils wait =
                    new WaitUtils(
                            DriverFactory.getDriver());

            wait.waitForUrlContains(
                    "overview");

            logger.info(
                    "Login successful");


            /*
             * Dynamic Account Type
             */

            String accountType =
                    Math.random()>0.5
                    ?
                    "SAVINGS"
                    :
                    "CHECKING";

            logger.info(
                    "Selected Account Type: "
                    + accountType);

            page.openAccountByType(
                    accountType);


            /*
             * Validation:
             * Account Created
             */

            Assert.assertTrue(
                    page.isAccountCreated(),
                    "Account creation failed");

            logger.info(
                    "Account created");


            /*
             * Validate account number
             */

            String newAccountId =
                    page.getNewAccountId();

            Assert.assertNotNull(
                    newAccountId);

            Assert.assertFalse(
                    newAccountId.isEmpty());

            logger.info(
                    "Generated Account Number: "
                    + newAccountId);


            /*
             * Transfer Funds
             */

            page.clickTransferFunds();

            wait.waitForUrlContains(
                    "transfer");


            /*
             * Dynamic timestamp
             */

            String timestamp =
                    new SimpleDateFormat(
                            "yyyyMMdd_HHmmss")
                            .format(
                                    new Date());


            String description=
                    transferDescription
                    +"_"
                    +timestamp;

            logger.info(
                    "Description: "
                    + description);


            page.enterAmount(
                    transferAmount);

            page.enterDescription(
                    description);

            page.selectDestinationAccount(
                    newAccountId);

            page.clickTransferButton();


            /*
             * Transfer validation
             */

            String transferMessage=
                    page.getTransferCompleteMessage();

            Assert.assertTrue(

                    transferMessage.contains(
                            "Complete"),

                    "Transfer failed");


            logger.info(
                    "Transfer successful");


            /*
             * Amount consistency validation
             */

            String actualAmount =
                    page.getTransferredAmount();

            Assert.assertTrue(

                    actualAmount.contains(
                            transferAmount),

                    "Transfer amount mismatch");


            logger.info(
                    "Amount validated");


            /*
             * Transaction consistency
             */

            logger.info(
                    "Generated Account : "
                    + newAccountId);


            // Validate transaction consistency
            String pageSource =
                    DriverFactory.getDriver()
                                 .getPageSource();

            Assert.assertTrue(pageSource.contains(
                            transferAmount)

                    ||

                    pageSource.contains(
                            "$"+transferAmount)

                    ||

                    pageSource.contains(
                            transferAmount+".00"),

                    "Transfer amount mismatch");


            logger.info(
                    "Transaction validated successfully");

        }

        catch(Exception e){

            logger.error(
                    "Test Failed: "
                    + e.getMessage());

            Assert.fail(
                    e.getMessage());
        }
    }
}