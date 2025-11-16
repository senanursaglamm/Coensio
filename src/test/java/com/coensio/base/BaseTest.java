package com.coensio.base;

import com.coensio.config.ConfigManager;
import com.coensio.pages.InventoryCompletionPage;
import com.coensio.pages.InventoryInstructionPage;
import com.coensio.pages.InventoryQuestionPage;
import com.coensio.utils.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class BaseTest {

    protected WebDriver driver;
    protected InventoryInstructionPage instructionPage;
    protected InventoryQuestionPage questionPage;
    protected InventoryCompletionPage completionPage;

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        initializePages();
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }

    private void initializePages() {
        instructionPage = new InventoryInstructionPage(driver);
        questionPage = new InventoryQuestionPage(driver);
        completionPage = new InventoryCompletionPage(driver);
    }

    protected void navigateToFirstTimeInventory() {
        driver.get(ConfigManager.getFirstTimeInventoryUrl());
    }

    protected void navigateToInProgressInventory() {
        driver.get(ConfigManager.getInProgressInventoryUrl());
    }

    protected void navigateToCompletionInventory() {
        driver.get(ConfigManager.getCompletionInventoryUrl());
    }
}

