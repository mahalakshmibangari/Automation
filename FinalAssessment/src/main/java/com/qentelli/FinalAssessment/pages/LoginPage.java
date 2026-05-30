package com.qentelli.FinalAssessment.pages;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.PageFactory;

import com.qentelli.FinalAssessment.utils.WaitUtils;

public class LoginPage {

    WebDriver driver;

    WaitUtils wait;

    public LoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(
                driver,
                this);

        wait = new WaitUtils(driver);
    }

    @FindBy(name = "username")
    WebElement username;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(xpath = "//input[@value='Log In']")
    WebElement loginButton;

    @FindBy(linkText = "Log Out")
    WebElement logoutButton;

    @FindBy(css = "h1.title")
    WebElement homePageTitle;

    public void login(
            String user,
            String pass) {

        wait.waitForVisibility(username);

        username.sendKeys(user);

        password.sendKeys(pass);

        loginButton.click();
    }

    public void logout() {

        wait.waitForVisibility(logoutButton);

        logoutButton.click();
    }

    public String getHomePageTitle() {

        wait.waitForVisibility(homePageTitle);

        return homePageTitle.getText();
    }
}