package com.coensio.tests;

import com.coensio.base.BaseTest;
import io.qameta.allure.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;


@Epic("Inventory Module")
@Feature("Inventory Instructions")
public class InventoryInstructionTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(InventoryInstructionTest.class);

    @Test(description = "TC_INSTRUCTION_001: Verify first time candidate instruction screen displays all required elements and sections")
    @Story("Instruction Screen Elements")
    @Severity(SeverityLevel.BLOCKER)
    public void firstTimeCandidateInstructionScreen() {
        navigateToFirstTimeInventory();

        // Verify inventory title/name is displayed
        String title = instructionPage.getInventoryTitle();
        Assert.assertNotNull(title, "Inventory title should be displayed");
        Assert.assertFalse(title.isEmpty(), "Inventory title should not be empty");
        logger.info("Inventory Title: {}", title);

        // Verify "Başlamadan önce bilmen gerekenler" heading
        Assert.assertTrue(instructionPage.isBeforeStartingHeadingDisplayed(),
            "'Başlamadan önce bilmen gerekenler' heading should be displayed");

        // Verify question count information (93 ifade)
        Assert.assertTrue(instructionPage.isQuestionCountInfoDisplayed(),
            "Question count information should be displayed");
        String questionCountText = instructionPage.getQuestionCountText();
        Assert.assertTrue(questionCountText.contains("93"),
            "Should mention 93 questions");
        logger.info("Question count: {}", questionCountText);

        // Verify flexible response information
        Assert.assertTrue(instructionPage.isFlexibleResponseInfoDisplayed(),
            "'Esnek Yanıtlama' information should be displayed");

        // Verify session management information
        Assert.assertTrue(instructionPage.isSessionManagementInfoDisplayed(),
            "'Oturum Yönetimi' information should be displayed");

        // Verify important reminder section
        Assert.assertTrue(instructionPage.isImportantReminderDisplayed(),
            "'Önemli Hatırlatma' section should be displayed");

        // Verify advices section
        Assert.assertTrue(instructionPage.isAdvicesHeadingDisplayed(),
            "'Tavsiyelerimiz/Başarılar' section should be displayed");
    }

    @Test(description = "TC_INSTRUCTION_002: Verify deadline information display")
    @Story("Deadline Information")
    @Severity(SeverityLevel.NORMAL)
    public void deadlineInformation() {
        navigateToFirstTimeInventory();

        // Check if deadline is displayed (Son Tamamlama Tarihi)
        if (instructionPage.isDeadlineInfoDisplayed()) {
            String deadlineText = instructionPage.getDeadlineText();
            Assert.assertNotNull(deadlineText, "Deadline text should not be null");
            logger.info("Deadline found: {}", deadlineText);
        } else {
            logger.info("No specific deadline set for this inventory (acceptable)");
        }
    }

    @Test(description = "TC_INSTRUCTION_003: Verify consent checkboxes are displayed and required")
    @Story("Consent Validation")
    @Severity(SeverityLevel.BLOCKER)
    public void consentCheckboxesDisplayed() {
        navigateToFirstTimeInventory();

        // Verify privacy policy checkbox is displayed
        Assert.assertTrue(instructionPage.isPrivacyPolicyCheckboxDisplayed(),
            "Privacy policy checkbox should be displayed");

        // Verify data processing consent checkbox is displayed
        Assert.assertTrue(instructionPage.isDataProcessingCheckboxDisplayed(),
            "Data processing consent checkbox should be displayed");

        // Verify button is initially disabled
        Assert.assertFalse(instructionPage.isStartInventoryButtonEnabled(),
            "'Envantere Başla' button should be disabled before accepting consents");

        logger.info("Both consent checkboxes are displayed and button is initially disabled");
    }

    @Test(description = "TC_INSTRUCTION_004: Verify button remains disabled when only data processing consent is accepted")
    @Story("Consent Validation")
    @Severity(SeverityLevel.CRITICAL)
    public void buttonDisabledWithOnlyDataProcessing() {
        navigateToFirstTimeInventory();

        // Accept only data processing consent checkbox
        instructionPage.acceptDataProcessingConsent();

        // Verify button is still disabled
        Assert.assertFalse(instructionPage.isStartInventoryButtonEnabled(),
            "'Envantere Başla' button should remain disabled when only data processing consent is accepted");

        logger.info("Button correctly remains disabled with only data processing consent accepted");
    }

    @Test(description = "TC_INSTRUCTION_005: Verify button becomes enabled after accepting both consents")
    @Story("Consent Validation")
    @Severity(SeverityLevel.BLOCKER)
    public void startInventoryButtonEnabledAfterConsent() {
        navigateToFirstTimeInventory();

        // Accept privacy policy and data processing consent
        instructionPage.acceptPrivacyPolicyAndConsent();

        // Verify button is now displayed and enabled
        Assert.assertTrue(instructionPage.isStartInventoryButtonDisplayed(),
            "'Envantere Başla' button should be displayed");

        // Verify button is enabled (not disabled)
        Assert.assertTrue(instructionPage.isStartInventoryButtonEnabled(),
            "'Envantere Başla' button should be enabled after consents");

        // Verify button is clickable (visible and not obscured)
        Assert.assertTrue(instructionPage.isStartInventoryButtonClickable(),
            "'Envantere Başla' button should be clickable");

        logger.info("Button successfully enabled after accepting both consents");
    }
}
