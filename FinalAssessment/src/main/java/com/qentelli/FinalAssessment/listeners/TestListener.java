package com.qentelli.FinalAssessment.listeners;

import org.testng.ITestContext;

import org.testng.ITestListener;

import org.testng.ITestResult;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;

import com.aventstack.extentreports.ExtentTest;

import com.qentelli.FinalAssessment.factory.DriverFactory;

import com.qentelli.FinalAssessment.reports.ExtentManager;

import com.qentelli.FinalAssessment.utils.ScreenshotUtils;

public class TestListener
implements ITestListener {

    ExtentReports extent =

            ExtentManager
            .getReportInstance();

    ExtentTest test;

    @Override
    public void onTestStart(
            ITestResult result) {

        test = extent.createTest(
                result.getName());

        System.out.println(
                "Test Started");
    }

    @Override
    public void onTestSuccess(
            ITestResult result) {

        test.pass("Test Passed");

        System.out.println(
                "Test Passed");
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        test.fail(
                result.getThrowable());

        System.out.println(
                "Test Failed");

        try {

            WebDriver driver =

                    DriverFactory.getDriver();

            if(driver != null) {

                String screenshotPath =

                        ScreenshotUtils
                        .captureScreenshot(

                                driver,

                                result.getName());

                test.addScreenCaptureFromPath(
                        screenshotPath);
            }

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(
            ITestContext context) {

        extent.flush();

        System.out.println(
                "Execution Finished");
    }
}