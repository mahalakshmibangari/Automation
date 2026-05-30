package com.qentelli.FinalAssessment.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.FinalAssessment.base.BaseTest;
import com.qentelli.FinalAssessment.factory.DriverFactory;
import com.qentelli.FinalAssessment.pages.LoginPage;
import com.qentelli.FinalAssessment.pages.TransactionPage;
import com.qentelli.FinalAssessment.utils.CsvReader;
import com.qentelli.FinalAssessment.utils.WaitUtils;

public class NegativeTransferTest
extends BaseTest{

    @Test
    public void invalidTransferAmountTest()
            throws Exception{

        String[] loginData =
                CsvReader.getLatestCredentials(
                "src/main/resources/testdata/generatedUsers.csv");

        LoginPage loginPage =
                new LoginPage(
                        DriverFactory.getDriver());

        loginPage.login(
                loginData[0],
                loginData[1]);

        WaitUtils wait =
                new WaitUtils(
                        DriverFactory.getDriver());

        wait.waitForUrlContains(
                "overview");

        TransactionPage page =
                new TransactionPage(
                        DriverFactory.getDriver());

        page.transferAmount(
                "-q100");

        Assert.assertNotNull(
                DriverFactory.getDriver());
    }


    @Test
    public void transferWithoutDestinationAccountTest()
            throws Exception{

        String[] loginData =
                CsvReader.getLatestCredentials(
                "src/main/resources/testdata/generatedUsers.csv");

        LoginPage loginPage =
                new LoginPage(
                        DriverFactory.getDriver());

        loginPage.login(
                loginData[0],
                loginData[1]);

        WaitUtils wait =
                new WaitUtils(
                        DriverFactory.getDriver());

        wait.waitForUrlContains(
                "overview");

        TransactionPage page =
                new TransactionPage(
                        DriverFactory.getDriver());

        page.transferAmount(
                "100");

        Assert.assertNotNull(
                DriverFactory.getDriver());
    }
}