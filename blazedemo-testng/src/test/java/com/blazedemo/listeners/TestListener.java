package com.blazedemo.listeners;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.blazedemo.base.BaseTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.*;

import java.io.File;

public class TestListener implements ITestListener {
    private static final Logger log = LogManager.getLogger(TestListener.class);
    private static final ExtentReports extent = ExtentManager.getExtent();
    private static final ThreadLocal<ExtentTest> testTL = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getMethod().getMethodName();
        log.info("START TEST: " + name);
        ExtentTest test = extent.createTest(name);
        testTL.set(test);
        test.info("Test started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testTL.get().pass("Test passed");
        log.info("END TEST (PASS): " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String name = result.getMethod().getMethodName();
        Throwable error = result.getThrowable();

        String errMsg = (error != null) ? error.getMessage() : "Unknown error";
        log.error("END TEST (FAIL): " + name + " reason: " + errMsg);

        ExtentTest test = testTL.get();
        if (test != null && error != null) {
            test.fail(error);
        } else if (test != null) {
            test.fail("Test failed with unknown error");
        }

        Object instance = result.getInstance();
        if (instance instanceof BaseTest bt) {
            String path = bt.takeScreenshot(name);

            if (path != null && new File(path).exists()) {
                try {
                    test.fail("Screenshot on failure",
                            MediaEntityBuilder.createScreenCaptureFromPath(path).build());
                } catch (Exception e) {
                    test.fail("Could not attach screenshot: " + e.getMessage());
                }
            } else {
                test.fail("Screenshot was not created.");
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = testTL.get();
        if (test != null) {
            test.skip("Test skipped");
        }
        log.info("END TEST (SKIP): " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        log.info("Extent report generated: reports/ExtentReport.html");
    }
}
