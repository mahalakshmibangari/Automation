package com.qentelli.FinalAssessment.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.Select;

import com.qentelli.FinalAssessment.utils.WaitUtils;

public class AccountServicePage {

    WebDriver driver;
    WaitUtils wait;

    public AccountServicePage(
            WebDriver driver){

        this.driver=driver;

        PageFactory.initElements(
                driver,
                this);

        wait =
                new WaitUtils(driver);
    }


    /*
     * Login Elements
     */

    @FindBy(name="username")
    WebElement username;

    @FindBy(name="password")
    WebElement password;

    @FindBy(xpath="//input[@value='Log In']")
    WebElement loginButton;



    /*
     * Open Account
     */

    @FindBy(linkText="Open New Account")
    WebElement openNewAccount;

    @FindBy(id="type")
    WebElement accountType;

    @FindBy(id="fromAccountId")
    WebElement fromAccount;

    @FindBy(xpath="//input[@value='Open New Account']")
    WebElement openAccountButton;

    @FindBy(id="newAccountId")
    WebElement newAccountId;



    /*
     * Transfer
     */

    @FindBy(linkText="Transfer Funds")
    WebElement transferFunds;

    @FindBy(id="amount")
    WebElement amount;

    @FindBy(id="description")
    WebElement description;

    @FindBy(id="toAccountId")
    WebElement toAccountId;

    @FindBy(xpath="//input[@value='Transfer']")
    WebElement transferButton;

    @FindBy(xpath="//h1[contains(text(),'Transfer Complete')]")
    WebElement transferCompleteMessage;



    /*
     * Result Page Elements
     */

    @FindBy(id="amountResult")
    WebElement transferAmountResult;

    @FindBy(id="fromAccountId")
    WebElement fromAccountResult;

    @FindBy(id="toAccountId")
    WebElement toAccountResult;



    /*
     * Login
     */

    public void login(
            String user,
            String pass){

        wait.waitForVisibility(
                username);

        username.clear();
        username.sendKeys(user);

        password.clear();
        password.sendKeys(pass);

        loginButton.click();
    }



    /*
     * Open Account
     */

    public void openAccountByType(
            String accountTypeValue){

        wait.waitForVisibility(
                openNewAccount);

        openNewAccount.click();

        wait.waitForVisibility(
                accountType);

        Select type=
                new Select(
                        accountType);

        type.selectByVisibleText(
                accountTypeValue);


        wait.waitForVisibility(
                fromAccount);

        Select account=
                new Select(
                        fromAccount);

        account.selectByIndex(0);


        JavascriptExecutor js=
                (JavascriptExecutor)
                        driver;

        js.executeScript(
                "arguments[0].scrollIntoView(true)",
                openAccountButton);

        try{

            openAccountButton.click();

        }

        catch(Exception e){

            js.executeScript(
                    "arguments[0].click();",
                    openAccountButton);
        }
    }



    /*
     * Account Validation
     */

    public boolean isAccountCreated(){

        try{

            wait.waitForVisibility(
                    newAccountId);

            return !newAccountId
                    .getText()
                    .trim()
                    .isEmpty();

        }

        catch(Exception e){

            return false;
        }
    }



    public String getNewAccountId(){

        wait.waitForVisibility(
                newAccountId);

        return newAccountId
                .getText()
                .trim();
    }



    /*
     * Transfer
     */

    public void clickTransferFunds(){

        wait.waitForVisibility(
                transferFunds);

        transferFunds.click();
    }



    public void enterAmount(
            String transferAmount){

        wait.waitForVisibility(
                amount);

        amount.clear();

        amount.sendKeys(
                transferAmount);
    }



    public void enterDescription(
            String desc){

        try{

            wait.waitForVisibility(
                    description);

            description.clear();

            description.sendKeys(
                    desc);

        }

        catch(Exception e){}
    }



    public void selectDestinationAccount(
            String accountId){

        wait.waitForVisibility(
                toAccountId);

        Select select=
                new Select(
                        toAccountId);

        select.selectByValue(
                accountId);
    }



    public void clickTransferButton(){

        wait.waitForVisibility(
                transferButton);

        transferButton.click();
    }



    /*
     * Validation Results
     */

    public String getTransferCompleteMessage(){

        try{

            wait.waitForVisibility(
                    transferCompleteMessage);

            return transferCompleteMessage
                    .getText();

        }

        catch(Exception e){

            return "";
        }
    }



    public String getTransferredAmount(){

        try{

            wait.waitForVisibility(
                    transferAmountResult);

            return transferAmountResult
                    .getText();

        }

        catch(Exception e){

            return "";
        }
    }



    public String getFromAccountResult(){

        try{

            wait.waitForVisibility(
                    fromAccountResult);

            return fromAccountResult
                    .getText();

        }

        catch(Exception e){

            return "";
        }
    }



    public String getToAccountResult(){

        try{

            wait.waitForVisibility(
                    toAccountResult);

            return toAccountResult
                    .getText();

        }

        catch(Exception e){

            return "";
        }
    }

}