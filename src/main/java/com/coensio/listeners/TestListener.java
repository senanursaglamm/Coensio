package com.coensio.listeners;

import com.coensio.config.ConfigManager;
import com.coensio.utils.DriverManager;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * TestNG Listener for test events and screenshot capture
 * Automatically attaches screenshots to Allure reports on test failure
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("========================================");
        System.out.println("TEST STARTED: " + result.getMethod().getMethodName());
        System.out.println("========================================");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("✓ TEST PASSED: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("✗ TEST FAILED: " + result.getMethod().getMethodName());
        System.out.println("Failure Reason: " + result.getThrowable().getMessage());

        // Take screenshot and attach to Allure report
        takeScreenshotForAllure();

        // Also save to file system if configured
        if (ConfigManager.screenshotOnFailure()) {
            takeScreenshot(result.getMethod().getMethodName());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("⊘ TEST SKIPPED: " + result.getMethod().getMethodName());
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║  INVENTORY TEST AUTOMATION - TEST EXECUTION STARTED       ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║  TEST EXECUTION COMPLETED                                  ║");
        System.out.println("║  Total Tests: " + context.getAllTestMethods().length);
        System.out.println("║  Passed: " + context.getPassedTests().size());
        System.out.println("║  Failed: " + context.getFailedTests().size());
        System.out.println("║  Skipped: " + context.getSkippedTests().size());
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
    }

    /**
     * Takes screenshot and attaches to Allure report
     * @return screenshot as byte array
     */
    @Attachment(value = "Screenshot on Failure", type = "image/png")
    private byte[] takeScreenshotForAllure() {
        try {
            WebDriver driver = DriverManager.getDriver();
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            System.err.println("Failed to take screenshot for Allure: " + e.getMessage());
            return new byte[0];
        }
    }

    /**
     * Takes screenshot and saves to file system
     * @param testName name of the test
     */
    private void takeScreenshot(String testName) {
        try {
            WebDriver driver = DriverManager.getDriver();
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File srcFile = screenshot.getScreenshotAs(OutputType.FILE);

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String screenshotPath = ConfigManager.getScreenshotPath() + testName + "_" + timestamp + ".png";

            Files.createDirectories(Paths.get(ConfigManager.getScreenshotPath()));
            Files.copy(srcFile.toPath(), Paths.get(screenshotPath));

            System.out.println("Screenshot saved: " + screenshotPath);
        } catch (IOException e) {
            System.err.println("Failed to take screenshot: " + e.getMessage());
        }
    }
}

