package com.blazedemo.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.time.Duration;

/**
 * BaseTest provides:
 * - Setup before each test
 * - Teardown after each test
 * - Screenshot utility for failed tests
 */
public abstract class BaseTest {
    protected WebDriver driver;
    protected final Logger log = LogManager.getLogger(this.getClass());

    @BeforeMethod
    public void setUp() {
        log.info("=== TEST SETUP START ===");

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        // options.addArguments("--headless=new"); // uncomment if you need headless run

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

        log.info("Browser started");
        log.info("=== TEST SETUP END ===");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        log.info("=== TEST TEARDOWN START ===");

        if (driver != null) {
            driver.quit();
            log.info("Browser closed");
        }

        log.info("=== TEST TEARDOWN END ===");
    }

    /**
     * Takes a screenshot and returns the path to the saved file.
     */
    public String takeScreenshot(String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            Path dir = Paths.get("screenshots");
            Files.createDirectories(dir);

            String fileName = testName + "_" + System.currentTimeMillis() + ".png";
            Path dest = dir.resolve(fileName);

            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            return dest.toString();
        } catch (IOException e) {
            log.error("Failed to take screenshot: " + e.getMessage());
            return null;
        }
    }
}
