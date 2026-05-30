package com.qentelli.FinalAssessment.reports;

import com.aventstack.extentreports.ExtentReports;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports extent;

    public static ExtentReports getReportInstance() {

        if(extent == null) {

            ExtentSparkReporter spark =

                    new ExtentSparkReporter(
                            "reports/ExtentReport.html");

            spark.config()

                    .setReportName(
                            "Automation Report");

            spark.config()

                    .setDocumentTitle(
                            "Execution Report");

            extent = new ExtentReports();

            extent.attachReporter(spark);
        }

        return extent;
    }
}