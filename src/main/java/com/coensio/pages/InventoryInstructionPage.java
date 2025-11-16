package com.coensio.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Inventory Instruction/Welcome Screen
 * Handles both first-time and returning candidate scenarios
 */
public class InventoryInstructionPage extends BasePage {

    // Locators - Updated with real page structure
    private final By inventoryTitle = By.xpath("//div[contains(@class, 'InventoryStartPage_assessmentTitle')]");

    // First Time Candidate - Real XPaths from page inspection
    private final By beforeStartingHeading = By.xpath("//div[contains(@class, 'InventoryStartPage_instructionsTitle')]");
    private final By questionCountInfo = By.xpath("//div[contains(@class, 'InventoryStartPage_progressText')]");
    private final By flexibleResponseInfo = By.xpath("//*[contains(text(), 'Envanterde toplam 93 Türkçe ifade')]");
    private final By sessionManagementInfo = By.xpath("//*[contains(text(), 'Envanterin tamamını yanıtlaman ortalama 30 dakika')]");
    private final By deadlineInfo = By.xpath("//*[contains(text(), '21 Kasım 2025')]");
    private final By importantReminderHeading = By.xpath("//*[contains(text(), 'Envantere başlamadan önce sakin ve uygun bir ortamda')]");
    private final By advicesHeading = By.xpath("//*[contains(text(), 'Başarılar dileriz')]");
    private final By startInventoryButton = By.xpath("//div[text() = 'Envantere Başla']/../../..");

    // Consent Checkboxes - Real XPaths
    private final By privacyPolicyCheckbox = By.xpath("(//div[contains(text(), 'Coensio')]/..)[1]/label");
    private final By dataProcessingCheckbox = By.xpath("//div[contains(text(), 'verilerimi işlemesine izin veriyorum.')]");

    // Continuing Candidate
    private final By welcomeBackHeading = By.xpath("//*[contains(text(), 'Envantere kaldığın yerden devam edebilirsin.')]");
    private final By progressInfo = By.xpath("//div[contains(@class, 'InventoryStartPage_progressText')]");
    private final By continueButton = By.xpath("//div[text() = 'Devam Et']/..");

    // Pop-up Modal (appears after clicking Continue button)
    private final By popupModal = By.xpath("//*[contains(text(), 'Envantere Devam Et')]");
    private final By popupContinueButton = By.xpath("(//div[text() = 'Devam Et'])[2]");
    private final By popupBackButton = By.xpath("//button[contains(text(), 'Geri Dön')]");

    public InventoryInstructionPage(WebDriver driver) {
        super(driver);
    }

    // First Time Candidate Methods
    @Step("Check if 'Before Starting' heading is displayed")
    public boolean isBeforeStartingHeadingDisplayed() {
        return seleniumUtils.isElementDisplayed(beforeStartingHeading);
    }

    @Step("Check if question count information is displayed")
    public boolean isQuestionCountInfoDisplayed() {
        return seleniumUtils.isElementDisplayed(questionCountInfo);
    }

    @Step("Get question count text")
    public String getQuestionCountText() {
        return seleniumUtils.getText(questionCountInfo);
    }

    @Step("Check if flexible response information is displayed")
    public boolean isFlexibleResponseInfoDisplayed() {
        return seleniumUtils.isElementDisplayed(flexibleResponseInfo);
    }

    @Step("Check if session management information is displayed")
    public boolean isSessionManagementInfoDisplayed() {
        return seleniumUtils.isElementDisplayed(sessionManagementInfo);
    }

    @Step("Check if deadline information is displayed")
    public boolean isDeadlineInfoDisplayed() {
        return seleniumUtils.isElementDisplayed(deadlineInfo);
    }

    @Step("Get deadline text")
    public String getDeadlineText() {
        return seleniumUtils.getText(deadlineInfo);
    }

    @Step("Check if important reminder is displayed")
    public boolean isImportantReminderDisplayed() {
        return seleniumUtils.isElementDisplayed(importantReminderHeading);
    }

    @Step("Check if advices heading is displayed")
    public boolean isAdvicesHeadingDisplayed() {
        return seleniumUtils.isElementDisplayed(advicesHeading);
    }

    @Step("Get inventory title")
    public String getInventoryTitle() {
        return seleniumUtils.getText(inventoryTitle);
    }

    @Step("Check if privacy policy checkbox is displayed")
    public boolean isPrivacyPolicyCheckboxDisplayed() {
        return seleniumUtils.isElementDisplayed(privacyPolicyCheckbox);
    }

    @Step("Check if data processing checkbox is displayed")
    public boolean isDataProcessingCheckboxDisplayed() {
        return seleniumUtils.isElementDisplayed(dataProcessingCheckbox);
    }

    @Step("Accept privacy policy and data processing consent")
    public void acceptPrivacyPolicyAndConsent() {
        // Scroll to checkboxes first
        if (seleniumUtils.isElementPresent(privacyPolicyCheckbox)) {
            seleniumUtils.scrollToElement(privacyPolicyCheckbox);
            seleniumUtils.click(privacyPolicyCheckbox);
        }

        if (seleniumUtils.isElementPresent(dataProcessingCheckbox)) {
            seleniumUtils.scrollToElement(dataProcessingCheckbox);
            seleniumUtils.click(dataProcessingCheckbox);
        }

        // Wait a moment for the button to become enabled
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Accept only privacy policy checkbox (for testing)
     */
    public void acceptPrivacyPolicy() {
        if (seleniumUtils.isElementPresent(privacyPolicyCheckbox)) {
            seleniumUtils.scrollToElement(privacyPolicyCheckbox);
            seleniumUtils.click(privacyPolicyCheckbox);
        }

        // Wait a moment for state update
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Accept only data processing consent checkbox (for testing)
     */
    public void acceptDataProcessingConsent() {
        if (seleniumUtils.isElementPresent(dataProcessingCheckbox)) {
            seleniumUtils.scrollToElement(dataProcessingCheckbox);
            seleniumUtils.click(dataProcessingCheckbox);
        }

        // Wait a moment for state update
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Step("Check if 'Start Inventory' button is displayed")
    public boolean isStartInventoryButtonDisplayed() {
        // Scroll to button first to make it visible
        if (seleniumUtils.isElementPresent(startInventoryButton)) {
            seleniumUtils.scrollToElement(startInventoryButton);
        }
        return seleniumUtils.isElementDisplayed(startInventoryButton);
    }

    @Step("Check if 'Start Inventory' button is enabled")
    public boolean isStartInventoryButtonEnabled() {
        // Scroll to button first
        if (seleniumUtils.isElementPresent(startInventoryButton)) {
            seleniumUtils.scrollToElement(startInventoryButton);
        }
        return seleniumUtils.isElementEnabled(startInventoryButton);
    }

    @Step("Check if 'Start Inventory' button is clickable")
    public boolean isStartInventoryButtonClickable() {
        // Scroll to button first
        if (seleniumUtils.isElementPresent(startInventoryButton)) {
            seleniumUtils.scrollToElement(startInventoryButton);
        }
        return seleniumUtils.isElementClickable(startInventoryButton);
    }

    @Step("Click 'Start Inventory' button")
    public void clickStartInventoryButton() {
        // Scroll to button before clicking
        seleniumUtils.scrollToElement(startInventoryButton);
        seleniumUtils.click(startInventoryButton);
    }

    // Continuing Candidate Methods
    @Step("Check if 'Welcome Back' heading is displayed")
    public boolean isWelcomeBackHeadingDisplayed() {
        return seleniumUtils.isElementDisplayed(welcomeBackHeading);
    }

    @Step("Get progress text")
    public String getProgressText() {
        return seleniumUtils.getText(progressInfo);
    }

    @Step("Check if 'Continue' button is displayed")
    public boolean isContinueButtonDisplayed() {
        return seleniumUtils.isElementDisplayed(continueButton);
    }

    @Step("Check if 'Continue' button is enabled")
    public boolean isContinueButtonEnabled() {
        return seleniumUtils.isElementEnabled(continueButton);
    }

    @Step("Click 'Continue' button")
    public void clickContinueButton() {
        seleniumUtils.click(continueButton);
    }

    @Step("Click 'Continue' button and handle popup modal")
    public void clickContinueAndHandlePopup() {
        // Click first Continue button
        clickContinueButton();

        // Wait for popup to appear
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // If popup appears, click Continue button in popup
        if (isPopupModalDisplayed()) {
            System.out.println("Pop-up modal detected, clicking Continue...");
            clickPopupContinueButton();

            // Wait for navigation to question screen
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Step("Check if popup modal is displayed")
    public boolean isPopupModalDisplayed() {
        return seleniumUtils.isElementDisplayed(popupModal);
    }

    public void clickPopupContinueButton() {
        seleniumUtils.click(popupContinueButton);
    }

    public void clickPopupBackButton() {
        seleniumUtils.click(popupBackButton);
    }
}
