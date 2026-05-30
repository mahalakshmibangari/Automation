package com.qentelli.FinalAssessment.utils;

import java.time.Duration;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

    WebDriver driver;

    public WaitUtils(WebDriver driver) {

        this.driver = driver;
    }
    public void waitForElementVisible(
            By locator){

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                locator));
    }
    public void waitForElementClickable(
            WebElement element){

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(
                                element));
    }

    public void waitForVisibility(
            WebElement element) {

        WebDriverWait wait =

                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(20));

        wait.until(

                ExpectedConditions
                .visibilityOf(element));
    }

    public void waitForUrlContains(
            String value) {

        WebDriverWait wait =

                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(20));

        wait.until(

                ExpectedConditions
                .urlContains(value));
    }

    public void waitForPageText(
            String text) {

        WebDriverWait wait =

                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(20));

        wait.until(

                ExpectedConditions
                .textToBePresentInElementLocated(

                        By.tagName("body"),

                        text));
    }
}