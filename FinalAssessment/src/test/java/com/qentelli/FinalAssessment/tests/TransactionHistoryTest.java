package com.qentelli.FinalAssessment.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.FinalAssessment.base.BaseTest;
import com.qentelli.FinalAssessment.factory.DriverFactory;
import com.qentelli.FinalAssessment.pages.LoginPage;
import com.qentelli.FinalAssessment.pages.TransactionPage;
import com.qentelli.FinalAssessment.utils.CsvReader;
import com.qentelli.FinalAssessment.utils.WaitUtils;

public class TransactionHistoryTest
extends BaseTest{

    @Test
    public void transactionHistoryValidationTest()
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


        String latestAccount =

                page.getLatestAccountNumber();

        System.out.println(
                "Latest Account:"
                + latestAccount);


        page.openLatestAccount();


        String openedAccount =

                page.getAccountNumber();

        System.out.println(
                "Opened Account:"
                + openedAccount);


        Assert.assertEquals(
                openedAccount,
                latestAccount);


        Assert.assertTrue(
                page.latestTransactionExists(),
                "No transaction found");


        String transaction =

                page.getLatestTransactionDescription();

        Assert.assertTrue(
                transaction.contains(
                        "Transfer"));


        String amount =

                page.getLatestTransactionAmount();

        Assert.assertFalse(
                amount.isEmpty());


        double balance =

                page.getCurrentBalance();

        double available =

                page.getAvailableBalance();


        Assert.assertEquals(
                balance,
                available);

        System.out.println(
                "Transaction History Passed");
    }
}