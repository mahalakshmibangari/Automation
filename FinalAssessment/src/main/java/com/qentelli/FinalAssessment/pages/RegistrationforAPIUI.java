package com.qentelli.FinalAssessment.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.FinalAssessment.base.BaseTest;
import com.qentelli.FinalAssessment.utils.WaitUtils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RegistrationforAPIUI extends BaseTest {

    WebDriver driver;
    WaitUtils wait;

    Logger logger =
            LogManager.getLogger(
                    RegistrationforAPIUI.class);

    public RegistrationforAPIUI(
            WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(
                driver,
                this);

        wait =
                new WaitUtils(driver);
    }

    @FindBy(linkText="Register")
    WebElement registerLink;

    @FindBy(id="customer.firstName")
    WebElement firstName;

    @FindBy(id="customer.lastName")
    WebElement lastName;

    @FindBy(id="customer.address.street")
    WebElement address;

    @FindBy(id="customer.address.city")
    WebElement city;

    @FindBy(id="customer.address.state")
    WebElement state;

    @FindBy(id="customer.address.zipCode")
    WebElement zipCode;

    @FindBy(id="customer.phoneNumber")
    WebElement phone;

    @FindBy(id="customer.ssn")
    WebElement ssn;

    @FindBy(id="customer.username")
    WebElement username;

    @FindBy(id="customer.password")
    WebElement password;

    @FindBy(id="repeatedPassword")
    WebElement confirmPassword;

    @FindBy(xpath="//input[@value='Register']")
    WebElement registerButton;

    @FindBy(xpath="//h1[contains(text(),'Welcome')]")
    WebElement successMessage;

    public void navigateToRegistrationPage() {

        wait.waitForVisibility(
                registerLink);

        registerLink.click();
    }

    public void registerCustomer(

            String first,
            String last,
            String addr,
            String cityName,
            String stateName,
            String zip,
            String phoneNumber,
            String ssnNumber,
            String userName,
            String passWord) {

        firstName.sendKeys(first);

        lastName.sendKeys(last);

        address.sendKeys(addr);

        city.sendKeys(cityName);

        state.sendKeys(stateName);

        zipCode.sendKeys(zip);

        phone.sendKeys(phoneNumber);

        ssn.sendKeys(ssnNumber);

        username.sendKeys(userName);

        password.sendKeys(passWord);

        confirmPassword.sendKeys(passWord);

        registerButton.click();

        logger.info(
                "User registration completed");
    }

    public String getSuccessMessage() {

        wait.waitForVisibility(
                successMessage);

        return successMessage.getText();
    }
}