package com.qentelli.FinalAssessment.pages;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.PageFactory;

import com.qentelli.FinalAssessment.utils.WaitUtils;

import com.qentelli.FinalAssessment.utils.DynamicDataUtils;

import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;

public class RegistrationPage {

    WebDriver driver;

    WaitUtils wait;

    Logger logger = LogManager.getLogger(RegistrationPage.class);

    String dynamicUsername;

    String dynamicPassword;

    public RegistrationPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(

                driver,

                this);

        wait = new WaitUtils(driver);
    }

    /*
     * Web Elements
     */

    @FindBy(linkText = "Register")
    WebElement registerLink;

    @FindBy(id = "customer.firstName")
    WebElement firstName;

    @FindBy(id = "customer.lastName")
    WebElement lastName;

    @FindBy(id = "customer.address.street")
    WebElement address;

    @FindBy(id = "customer.address.city")
    WebElement city;

    @FindBy(id = "customer.address.state")
    WebElement state;

    @FindBy(id = "customer.address.zipCode")
    WebElement zipCode;

    @FindBy(id = "customer.phoneNumber")
    WebElement phone;

    @FindBy(id = "customer.ssn")
    WebElement ssn;

    @FindBy(id = "customer.username")
    WebElement username;

    @FindBy(id = "customer.password")
    WebElement password;

    @FindBy(id = "repeatedPassword")
    WebElement confirmPassword;

    @FindBy(xpath = "//input[@value='Register']")
    WebElement registerButton;

    @FindBy(xpath = "//h1[contains(text(),'Welcome')]")
    WebElement successMessage;

    @FindBy(id = "customer.lastName.errors")
    WebElement lastNameError;

    /*
     * Click Register Link
     */

    public void clickRegister() {

        wait.waitForVisibility(
                registerLink);

        registerLink.click();
    }

    /*
     * Registration Method
     */

    public void registerUser(

            String first,

            String last,

            String addr,

            String cityName,

            String stateName,

            String zip,

            String phoneNumber,

            String ssnNumber) {

        dynamicUsername =
       		 DynamicDataUtils.getDynamicUsername();

        dynamicPassword = DynamicDataUtils.getDynamicPassword();

        logger.info("Registering user with username: " + dynamicUsername);

        wait.waitForVisibility(
                firstName);

        firstName.sendKeys(first);

        lastName.sendKeys(last);

        address.sendKeys(addr);

        city.sendKeys(cityName);

        state.sendKeys(stateName);

        zipCode.sendKeys(zip);

        phone.sendKeys(phoneNumber);

        ssn.sendKeys(ssnNumber);

        username.sendKeys(dynamicUsername);

        password.sendKeys(dynamicPassword);

        confirmPassword.sendKeys(dynamicPassword);

        registerButton.click();

        System.out.println(
                "Generated Username : "
                + dynamicUsername);

        System.out.println(
                "Generated Password : "
                + dynamicPassword);

        logger.info("Generated Password : " + dynamicPassword);
    }

    /*
     * Success Message
     */

    public String getSuccessMessage() {

        wait.waitForVisibility(
                successMessage);

        return successMessage.getText();
    }

    /*
     * Negative Validation
     */

    public String getLastNameError() {

        wait.waitForVisibility(
                lastNameError);

        return lastNameError.getText();
    }

    /*
     * Dynamic Username Getter
     */

    public String getDynamicUsername() {

        return dynamicUsername;
    }

    /*
     * Dynamic Password Getter
     */

    public String getDynamicPassword() {

        return dynamicPassword;
    }
}