package com.coensio.tests;

import com.coensio.base.BaseTest;
import com.coensio.enums.InventoryResponseOption;
import io.qameta.allure.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Random;

@Epic("Inventory Module")
@Feature("Inventory Completion")
public class InventoryCompletionTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(InventoryCompletionTest.class);
    private static final Random random = new Random();

    @Test(description = "TC_COMPLETION_001: Answer all 93 questions randomly and verify Submit button becomes enabled")
    @Story("Complete Full Inventory")
    @Severity(SeverityLevel.CRITICAL)
    @Description("This test validates the complete inventory flow from instruction screen to submission")
    public void answerAllQuestionsAndSubmit() {
        // Navigate to first-time inventory (start from instruction screen)
        navigateToCompletionInventory();

        if (instructionPage.isPrivacyPolicyCheckboxDisplayed()) {
            instructionPage.acceptPrivacyPolicyAndConsent();
            logger.info("Accepted privacy policy and consent");

            instructionPage.clickStartInventoryButton();
            logger.info("Clicked 'Envantere Başla' button");
        }

        logger.info("Starting to answer all 93 questions with random selections...");

        // Answer all 93 questions with random options
        InventoryResponseOption[] options = {
            InventoryResponseOption.KESINLIKLE_KATILMIYORUM,
            InventoryResponseOption.KATILMIYORUM,
            InventoryResponseOption.KARARSIZIM,
            InventoryResponseOption.KATILIYORUM
        };

        for (int i = 1; i <= 93; i++) {
            // Get current question number to verify we're on the right question
            int currentQuestion = questionPage.getCurrentQuestionNumberFromSidebar();
            logger.info("Answering question {}/93", currentQuestion);

            // Select random option from 4 choices (not including KESINLIKLE_KATILIYORUM for variety)
            InventoryResponseOption randomOption = options[random.nextInt(options.length)];
            questionPage.answerCurrentQuestion(randomOption);
            logger.info("Selected option: {}", randomOption);

            // Wait for auto-navigation (except for last question)
            if (i < 93) {
                try {
                    Thread.sleep(1500); // Wait for auto-navigation to next question
                } catch (InterruptedException e) {
                    logger.error("Thread interrupted during wait", e);
                }
            }
        }

        logger.info("All 93 questions answered successfully");

        // Wait a bit for UI to update
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify Submit button is now displayed and enabled
        Assert.assertTrue(questionPage.isSubmitButtonDisplayed(),
            "'Gönder' button should be displayed after answering all questions");

        Assert.assertTrue(questionPage.isSubmitButtonEnabled(),
            "'Gönder' button should be enabled when all 93 questions are answered");

        logger.info("Submit button is enabled, clicking to submit inventory...");

        // Click Submit button
        questionPage.clickSubmitButton();

        logger.info("Inventory submitted successfully");

        // Wait for completion page to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify we're on completion page
        Assert.assertTrue(completionPage.isCompletionPageDisplayed(),
            "Should navigate to completion page after submission");

        logger.info("Navigated to completion page successfully");
    }

    @Test(description = "TC_COMPLETION_002: Verify completion screen displays all required elements")
    @Story("Completion Screen Validation")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Validates that completion screen shows success message, date/time, evaluation message, and NO auto-apply CTA")
    public void completionScreenElements() {
        // Navigate to already completed inventory
        navigateToCompletionInventory();

        // Verify completion page is displayed
        Assert.assertTrue(completionPage.isCompletionPageDisplayed(),
            "Completion page should be displayed");

        logger.info("Completion page is displayed");

        // ===== PART 1: Verify Success Message =====
        Assert.assertTrue(completionPage.isSuccessMessageDisplayed(),
            "Success message should be displayed");

        String successMessage = completionPage.getSuccessMessage();
        Assert.assertNotNull(successMessage, "Success message should not be null");
        Assert.assertTrue(successMessage.contains("Başarıyla Tamamladınız") ||
                         successMessage.contains("Envanteri Başarıyla Tamamladınız"),
            "Success message should contain 'Başarıyla Tamamladınız'");

        logger.info("Success Message: {}", successMessage);

        // ===== PART 2: Verify Completion Date and Time =====
        Assert.assertTrue(completionPage.isCompletionDateTimeDisplayed(),
            "Completion date and time should be displayed");

        String dateTime = completionPage.getCompletionDateTime();
        Assert.assertNotNull(dateTime, "Completion date/time should not be null");
        Assert.assertFalse(dateTime.isEmpty(), "Completion date/time should not be empty");

        logger.info("Completion Date/Time: {}", dateTime);

        // ===== PART 3: Verify Evaluation Message =====
        Assert.assertTrue(completionPage.isEvaluationMessageDisplayed(),
            "Evaluation message should be displayed");

        String evaluationMessage = completionPage.getEvaluationMessage();
        Assert.assertNotNull(evaluationMessage, "Evaluation message should not be null");
        Assert.assertTrue(evaluationMessage.contains("değerlendiriliyor") ||
                         evaluationMessage.contains("Sonuçlarınız"),
            "Evaluation message should mention 'Sonuçlarınız değerlendiriliyor'");

        logger.info("Evaluation Message: {}", evaluationMessage);

        boolean npsDisplayed = completionPage.isNpsSectionDisplayed();
        if (npsDisplayed) {
            logger.info("NPS section is displayed (optional feature)");
        } else {
            logger.info("NPS section is not displayed (this is acceptable as it's optional)");
        }

        // ===== PART 5: Verify NO Auto-apply CTA =====
        boolean autoApplyCTAExists = completionPage.isAutoApplyCTADisplayed();
        Assert.assertFalse(autoApplyCTAExists,
            "Auto-apply CTA should NOT be displayed on completion page");

        logger.info("Auto-apply CTA is correctly NOT displayed");

    }
}
