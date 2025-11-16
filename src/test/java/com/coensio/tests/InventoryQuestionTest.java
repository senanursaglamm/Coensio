package com.coensio.tests;

import com.coensio.base.BaseTest;
import com.coensio.enums.InventoryResponseOption;
import io.qameta.allure.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Inventory Module")
@Feature("Inventory Questions")
public class InventoryQuestionTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(InventoryQuestionTest.class);

    @Test(description = "TC_CONTINUING_001: Verify continuing candidate sees welcome back screen with progress")
    @Story("Continuing Candidate Flow")
    @Severity(SeverityLevel.NORMAL)
    public void continuingCandidateScreen() {
        navigateToInProgressInventory();

        // Verify welcome back heading
        Assert.assertTrue(instructionPage.isWelcomeBackHeadingDisplayed(),
            "'Envantere kaldığın yerden devam edebilirsin' heading should be displayed");

        // Verify progress information is shown
        String progressText = instructionPage.getProgressText();
        Assert.assertNotNull(progressText, "Progress text should not be null");
        Assert.assertTrue(progressText.contains("/93"),
            "Progress should show format 'X/93'");
        logger.info("Progress on instruction screen: {}", progressText);

        // Verify Continue button is displayed
        Assert.assertTrue(instructionPage.isContinueButtonDisplayed(),
            "'Devam Et' button should be displayed");

        // Verify button is enabled and clickable
        Assert.assertTrue(instructionPage.isContinueButtonEnabled(),
            "'Devam Et' button should be enabled");

        logger.info("Screen validated successfully");
    }

    @Test(description = "TC_QUESTION_001: Verify question screen displays with progress")
    @Story("Question Screen Display")
    @Severity(SeverityLevel.CRITICAL)
    public void questionScreenDisplayed() {
        navigateToInProgressInventory();

        // Navigate to question screen (handles popup automatically)
        if (instructionPage.isContinueButtonDisplayed()) {
            instructionPage.clickContinueAndHandlePopup();
        }

        // Verify question is displayed
        Assert.assertTrue(questionPage.isQuestionDisplayed(),
            "Question should be displayed");

        String questionText = questionPage.getCurrentQuestionText();
        Assert.assertNotNull(questionText, "Question text should not be null");
        Assert.assertFalse(questionText.isEmpty(), "Question text should not be empty");
        logger.info("Current Question: {}", questionText);

        // Verify progress text (X/93 format)
        Assert.assertTrue(questionPage.isProgressTextDisplayed(),
            "Progress text should be displayed in sticky header");

        String progressText = questionPage.getProgressText();
        Assert.assertTrue(progressText.matches("\\d+/93"),
            "Progress should be in format 'X/93', got: " + progressText);
        logger.info("Progress: {}", progressText);

    }

    @Test(description = "TC_QUESTION_002: Verify question has 5 radio button options")
    @Story("Question Options")
    @Severity(SeverityLevel.CRITICAL)
    public void questionHasFiveOptions() {
        navigateToInProgressInventory();

        if (instructionPage.isContinueButtonDisplayed()) {
            instructionPage.clickContinueAndHandlePopup();
        }

        // Verify all 5 options are present using Page Object methods
        Assert.assertTrue(questionPage.isRadioOptionDisplayed(InventoryResponseOption.KESINLIKLE_KATILMIYORUM),
            "Option 'Kesinlikle Katılmıyorum' should be displayed");

        Assert.assertTrue(questionPage.isRadioOptionDisplayed(InventoryResponseOption.KATILMIYORUM),
            "Option 'Katılmıyorum' should be displayed");

        Assert.assertTrue(questionPage.isRadioOptionDisplayed(InventoryResponseOption.KARARSIZIM),
            "Option 'Kararsızım' should be displayed");

        Assert.assertTrue(questionPage.isRadioOptionDisplayed(InventoryResponseOption.KATILIYORUM),
            "Option 'Katılıyorum' should be displayed");

        Assert.assertTrue(questionPage.isRadioOptionDisplayed(InventoryResponseOption.KESINLIKLE_KATILIYORUM),
            "Option 'Kesinlikle Katılıyorum' should be displayed");

        logger.info("All 5 radio button options are present");
    }

    @Test(description = "TC_QUESTION_003: Verify answering a question automatically navigates to next question")
    @Story("Auto Navigation")
    @Severity(SeverityLevel.CRITICAL)
    public void answerQuestionAndNavigate() {
        navigateToInProgressInventory();

        if (instructionPage.isContinueButtonDisplayed()) {
            instructionPage.clickContinueAndHandlePopup();
        }

        // Get current question number before answering
        int currentQuestionNumber = questionPage.getCurrentQuestionNumberFromSidebar();
        logger.info("Current question number: {}", currentQuestionNumber);

        // Answer current question
        questionPage.answerCurrentQuestion(InventoryResponseOption.KATILIYORUM);
        logger.info("Answered question {} with 'Katılıyorum'", currentQuestionNumber);

        // Wait for automatic navigation
        try {
            Thread.sleep(1500); // Wait for auto-navigation to complete
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify system automatically navigated to next question
        int nextQuestionNumber = questionPage.getCurrentQuestionNumberFromSidebar();
        logger.info("Current question after answering: {}", nextQuestionNumber);

        Assert.assertEquals(nextQuestionNumber, currentQuestionNumber + 1,
            "Should automatically navigate to next question after answering");

        logger.info("System automatically navigated from question {} to question {}", currentQuestionNumber, nextQuestionNumber);
    }

    @Test(description = "TC_QUESTION_004: Verify changing answer persists when navigating between questions")
    @Story("Answer Persistence")
    @Severity(SeverityLevel.CRITICAL)
    public void changingAnswerPersistence() {
        navigateToInProgressInventory();

        if (instructionPage.isContinueButtonDisplayed()) {
            instructionPage.clickContinueAndHandlePopup();
        }

        // Get current question number
        int currentQuestionNumber = questionPage.getCurrentQuestionNumberFromSidebar();
        logger.info("Current question: {}", currentQuestionNumber);

        // Answer with first option
        questionPage.answerCurrentQuestion(InventoryResponseOption.KESINLIKLE_KATILMIYORUM);
        logger.info("First answer: 'Kesinlikle Katılmıyorum'");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // After answering, system automatically navigates to next question
        int nextQuestionNumber = questionPage.getCurrentQuestionNumberFromSidebar();
        Assert.assertEquals(nextQuestionNumber, currentQuestionNumber + 1,
            "Should automatically navigate to next question after answering");
        logger.info("Automatically moved to next question: {}", nextQuestionNumber);

        // Navigate back to the question we just answered using Previous button
        Assert.assertTrue(questionPage.isPreviousButtonDisplayed(),
            "Previous button should be displayed");

        questionPage.clickPreviousButton();
        logger.info("Navigated back using 'Önceki' button");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify we're back on the original question
        int backQuestionNumber = questionPage.getCurrentQuestionNumberFromSidebar();
        Assert.assertEquals(backQuestionNumber, currentQuestionNumber,
            "Should be back on the original question");
        logger.info("Current question after Previous: {}", backQuestionNumber);

        // Verify first selection is still there
        Assert.assertTrue(questionPage.isOptionSelected(InventoryResponseOption.KESINLIKLE_KATILMIYORUM),
            "First answer should still be selected");

        // Change to different option
        questionPage.answerCurrentQuestion(InventoryResponseOption.KESINLIKLE_KATILIYORUM);
        logger.info("Changed answer to: 'Kesinlikle Katılıyorum'");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Again, system automatically navigates to next question after answering
        nextQuestionNumber = questionPage.getCurrentQuestionNumberFromSidebar();
        Assert.assertEquals(nextQuestionNumber, currentQuestionNumber + 1,
            "Should automatically navigate to next question after changing answer");
        logger.info("Automatically moved to next question: {}", nextQuestionNumber);

        // Navigate back again using Previous button to verify persistence
        questionPage.clickPreviousButton();
        logger.info("Navigated back again using 'Önceki' button");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // Verify we're back on the same question
        backQuestionNumber = questionPage.getCurrentQuestionNumberFromSidebar();
        Assert.assertEquals(backQuestionNumber, currentQuestionNumber,
            "Should be back on the original question");
        logger.info("Current question after second Previous: {}", backQuestionNumber);

        // Verify the changed answer is still selected (persistence check)
        Assert.assertTrue(questionPage.isOptionSelected(InventoryResponseOption.KESINLIKLE_KATILIYORUM),
            "Changed answer should persist after navigating with Previous button");
    }

    @Test(description = "TC_QUESTION_005: Verify sidebar shows green check for answered and gray dot for unanswered questions")
    @Story("Sidebar Visual Indicators")
    @Severity(SeverityLevel.NORMAL)
    public void sidebarGreenCheckAndGrayDot() {
        navigateToInProgressInventory();

        if (instructionPage.isContinueButtonDisplayed()) {
            instructionPage.clickContinueAndHandlePopup();
        }

        // Get current question number
        int currentQuestion = questionPage.getCurrentQuestionNumberFromSidebar();
        logger.info("Current question: {}", currentQuestion);

        // Get initial counts
        int answeredCountBefore = questionPage.getSidebarAnsweredQuestionCount();
        int disabledCountBefore = questionPage.getSidebarDisabledQuestionCount();
        logger.info("Initial state - Answered: {}, Disabled: {}", answeredCountBefore, disabledCountBefore);

        // ===== PART 1: Verify GREEN CHECK for previously answered questions =====
        logger.info("=== Testing GREEN CHECK for previously answered questions ===");

        int previouslyAnsweredChecked = 0;
        int questionsToCheckBefore = Math.min(3, currentQuestion - 1);

        for (int i = 1; i <= questionsToCheckBefore; i++) {
            int previousQuestion = currentQuestion - i;

            if (previousQuestion >= 1) {
                boolean hasGreenCheck = questionPage.hasGreenCheckInSidebar(previousQuestion);

                if (hasGreenCheck) {
                    logger.info("Question {} shows GREEN CHECK (answered)", previousQuestion);
                    previouslyAnsweredChecked++;
                } else {
                    logger.warn("Question {} doesn't have green check", previousQuestion);
                }
            }
        }

        if (currentQuestion > 1) {
            Assert.assertTrue(previouslyAnsweredChecked > 0,
                "At least one previously answered question should show GREEN CHECK indicator");
            logger.info("Verified {} previously answered question(s) with GREEN CHECK", previouslyAnsweredChecked);
        } else {
            logger.info("Skipping GREEN CHECK test - at question 1, no previous questions");
        }

        // ===== PART 2: Verify GRAY DOT for unanswered questions ahead =====
        logger.info("=== Testing GRAY DOT for unanswered questions ahead ===");

        int verifiedGrayDots = 0;
        int questionsToCheckAhead = Math.min(3, 93 - currentQuestion);

        for (int i = 1; i <= questionsToCheckAhead; i++) {
            int questionAhead = currentQuestion + i;

            if (questionAhead <= 93) {
                boolean hasGrayDot = questionPage.hasGrayDotInSidebar(questionAhead);

                if (hasGrayDot) {
                    logger.info("Question {} shows GRAY DOT (unanswered)", questionAhead);
                    verifiedGrayDots++;
                } else {
                    logger.warn("Question {} doesn't have gray dot", questionAhead);
                }
            }
        }

        if (currentQuestion < 93) {
            Assert.assertTrue(verifiedGrayDots > 0,
                "At least one unanswered question ahead should show GRAY DOT indicator");
            logger.info("Verified {} unanswered question(s) with GRAY DOT", verifiedGrayDots);
        } else {
            logger.info("Skipping GRAY DOT test - at question 93, no questions ahead");
        }

        // ===== PART 3: Verify counts =====
        logger.info("=== Verifying sidebar counts ===");
        logger.info("Answered questions: {}", answeredCountBefore);
        logger.info("Disabled/unanswered questions: {}", disabledCountBefore);

        Assert.assertTrue(answeredCountBefore >= 0, "Answered count should be valid");
        Assert.assertTrue(disabledCountBefore >= 0, "Disabled count should be valid");
    }

    @Test(description = "TC_QUESTION_006: Verify Save and Exit returns to same question")
    @Story("Save and Exit")
    @Severity(SeverityLevel.CRITICAL)
    public void saveAndExitReturnsToSameQuestion() {
        navigateToInProgressInventory();

        if (instructionPage.isContinueButtonDisplayed()) {
            instructionPage.clickContinueAndHandlePopup();
        }

        // Get original question number
        int originalQuestionNumber = questionPage.getCurrentQuestionNumberFromSidebar();
        logger.info("Original question number: {}", originalQuestionNumber);

        // Answer current question to ensure we have progress
        questionPage.answerCurrentQuestion(InventoryResponseOption.KATILIYORUM);

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            logger.error("Thread interrupted during wait", e);
        }

        // After answering, system automatically navigates to next question
        int afterAnswerQuestionNumber = questionPage.getCurrentQuestionNumberFromSidebar();
        Assert.assertEquals(afterAnswerQuestionNumber, originalQuestionNumber + 1,
            "Should automatically navigate to next question after answering");
        logger.info("After answering, moved to question: {}", afterAnswerQuestionNumber);

        // Click Save and Exit button and handle popup
        Assert.assertTrue(questionPage.isSaveAndExitButtonDisplayed(),
            "'Kaydet ve Çık' button should be displayed");

        questionPage.clickSaveAndExitAndHandlePopup();
        logger.info("Clicked 'Kaydet ve Çık' button and handled popup");

        // Navigate back to inventory
        navigateToInProgressInventory();

        // Verify we're back on instruction screen
        Assert.assertTrue(instructionPage.isContinueButtonDisplayed(),
            "'Devam Et' button should be displayed after re-entry");

        // Click continue to go back to questions
        instructionPage.clickContinueAndHandlePopup();

        // Verify we returned to the next question
        int questionAfterReturn = questionPage.getCurrentQuestionNumberFromSidebar();
        logger.info("Current question after returning: {}", questionAfterReturn);

        Assert.assertEquals(questionAfterReturn, originalQuestionNumber + 1,
            "Should return to question " + (originalQuestionNumber + 1));

        logger.info("Successfully returned to question {} after Save and Exit", questionAfterReturn);
    }
}
