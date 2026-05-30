package com.qentelli.FinalAssessment.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qentelli.FinalAssessment.utils.WaitUtils;

public class TransactionPage {

    WebDriver driver;
    WaitUtils wait;

    public TransactionPage(
            WebDriver driver){

        this.driver = driver;

        wait =
                new WaitUtils(driver);
    }

    /*
     * Accounts Overview
     */

    By accountRows =
            By.cssSelector(
                    "#accountTable tbody tr");


    /*
     * Account Details
     */

    By accountNumber =
            By.id(
                    "accountId");

    By balance =
            By.id(
                    "balance");

    By availableBalance =
            By.id(
                    "availableBalance");


    /*
     * Transfer
     */

    By transferFunds =
            By.linkText(
                    "Transfer Funds");

    By amount =
            By.id(
                    "amount");

    By transferButton =
            By.xpath(
                    "//input[@value='Transfer']");



    /*
     * Transaction Activity
     */

    By transactionTable =
            By.id(
                    "transactionTable");

    By latestTransaction =
            By.cssSelector(
                    "#transactionTable tbody tr:first-child td:nth-child(2)");

    By latestCredit =
            By.cssSelector(
                    "#transactionTable tbody tr:first-child td:nth-child(4)");



    /*
     * Get latest account
     */

    public String getLatestAccountNumber(){

        List<WebElement> rows =
                driver.findElements(
                        accountRows);

        // Ignore total row

        WebElement latestRow =
                rows.get(
                        rows.size()-2);

        String accountNumber =

                latestRow
                .findElement(
                        By.tagName(
                                "a"))
                .getText()
                .trim();

        return accountNumber;
    }



    /*
     * Open latest account
     */

    public void openLatestAccount(){

        List<WebElement> rows =
                driver.findElements(
                        accountRows);

        WebElement latestRow =
                rows.get(
                        rows.size()-2);

        latestRow
                .findElement(
                        By.tagName(
                                "a"))
                .click();

        try{

            Thread.sleep(
                    3000);

        }

        catch(Exception e){

        }
    }



    /*
     * Get account number
     */

    public String getAccountNumber(){

        try{

            Thread.sleep(
                    2000);

            WebElement accountElement =

                    driver.findElement(
                            accountNumber);

            return accountElement
                    .getText()
                    .trim();

        }

        catch(Exception e){

            return "";
        }
    }



    /*
     * Negative transfer
     */

    public void transferAmount(
            String transferAmount){

        driver.findElement(
                transferFunds)
                .click();

        wait.waitForUrlContains(
                "transfer");

        driver.findElement(
                amount)
                .clear();

        driver.findElement(
                amount)
                .sendKeys(
                        transferAmount);

        driver.findElement(
                transferButton)
                .click();
    }



    /*
     * Transaction validation
     */

    public boolean latestTransactionExists(){

        return driver
                .findElements(
                        transactionTable)
                .size()>0;
    }


    public String getLatestTransactionDescription(){

        try{

            return driver
                    .findElement(
                            latestTransaction)
                    .getText()
                    .trim();

        }

        catch(Exception e){

            return "";
        }
    }


    public String getLatestTransactionAmount(){

        try{

            return driver
                    .findElement(
                            latestCredit)
                    .getText()
                    .trim();

        }

        catch(Exception e){

            return "";
        }
    }



    /*
     * Balance validations
     */

    public double getCurrentBalance(){

        try{

            String value=

                    driver
                    .findElement(
                            balance)
                    .getText()
                    .replace(
                            "$","");

            return Double.parseDouble(
                    value);

        }

        catch(Exception e){

            return 0;
        }
    }



    public double getAvailableBalance(){

        try{

            String value=

                    driver
                    .findElement(
                            availableBalance)
                    .getText()
                    .replace(
                            "$","");

            return Double.parseDouble(
                    value);

        }

        catch(Exception e){

            return 0;
        }
    }

}