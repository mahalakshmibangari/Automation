package com.qentelli.FinalAssessment.factory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.firefox.FirefoxDriver;

import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import com.qentelli.FinalAssessment.utils.ConfigReader;

public class DriverFactory {

    public static ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    public static void initializeBrowser() {

        String browserType = 
            ConfigReader.getProperties()
                .getProperty("browser", "chrome")
                .toLowerCase();

        int implicitWait = Integer.parseInt(
            ConfigReader.getProperties()
                .getProperty("implicitWait", "10"));

        initializeBrowserByType(browserType);

        getDriver().manage().window().maximize();

        getDriver().manage().timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(implicitWait));
    }

    private static void initializeBrowserByType(
            String browserType) {

        switch(browserType) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver.set(new FirefoxDriver());
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver.set(new EdgeDriver());
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                driver.set(new ChromeDriver());
                break;
        }
    }

    public static WebDriver getDriver() {

        return driver.get();
    }

    public static void quitBrowser() {

        WebDriver currentDriver = getDriver();
        
        if(currentDriver != null) {
            currentDriver.quit();
        }

        driver.remove();
    }
}