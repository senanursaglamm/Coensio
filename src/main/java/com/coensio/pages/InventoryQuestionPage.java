package com.coensio.pages;

import com.coensio.enums.InventoryResponseOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for Inventory Question Screen
 * Handles all 93 questions, progress tracking, sidebar, and submission
 * Updated with real XPaths from Chrome DevTools inspection
 */
public class InventoryQuestionPage extends BasePage {

    // Sticky Header Locators - UPDATED WITH REAL CLASS NAMES
    private final By progressText = By.xpath("//span[contains(@class, 'InventoryQuestionPage_progressText')]");
    private final By progressBar = By.xpath("//div[contains(@class, 'InventoryQuestionPage_progressBar')] | //*[@role='progressbar']");
    private final By progressPercentage = By.xpath("//*[contains(text(), 'Tamamlandı')]");

    // Question Locators - UPDATED
    private final By questionText = By.xpath("//div[contains(@class, 'InventoryQuestionPage_questionDescription')]");
    private final By questionHeader = By.xpath("//div[contains(@class, 'InventoryQuestionPage_questionHeader')]");

    // Radio Button Options - UPDATED
    private final By allRadioOptions = By.xpath("//label[contains(@class, 'InventoryQuestionPage_likertOption')]");

    // Navigation Buttons - UPDATED
    private final By previousButton = By.xpath("//*[text() = 'Önceki']");
    private final By nextButton = By.xpath("//button[contains(text(), 'Sonraki')]");
    private final By saveAndExitButton = By.xpath("//*[text() = 'Kaydet ve Çık']");
    private final By submitButton = By.xpath("//button[contains(text(), 'Gönder')]");

    // Save and Exit Pop-up
    private final By saveAndExitPopupButton = By.xpath("(//*[text() = 'Kaydet ve Çık'])[last()]");

    // Sidebar Question Numbers - UPDATED
    private final By sidebarQuestionButtons = By.xpath("//button[contains(@class, 'InventoryQuestionPage_questionButton')]");
    private final By answeredQuestions = By.xpath("//button[contains(@class, 'InventoryQuestionPage_answered')]");
    private final By currentQuestion = By.xpath("//button[contains(@class, 'InventoryQuestionPage_current')]");
    private final By disabledQuestions = By.xpath("//button[contains(@class, 'InventoryQuestionPage_disabled')]");

    // Auto-save indicator
    private final By autoSaveIndicator = By.xpath("//*[contains(text(), 'Kaydedildi') or contains(@class, 'saved')]");

    public InventoryQuestionPage(WebDriver driver) {
        super(driver);
    }

    // Progress Methods
    @Step("Check if progress text is displayed")
    public boolean isProgressTextDisplayed() {
        return seleniumUtils.isElementDisplayed(progressText);
    }

    @Step("Get progress text (e.g., '16/93')")
    public String getProgressText() {
        return seleniumUtils.getText(progressText);
    }

    @Step("Get progress percentage")
    public String getProgressPercentage() {
        return seleniumUtils.getText(progressPercentage);
    }

    @Step("Get number of answered questions")
    public int getAnsweredQuestionCount() {
        String progress = getProgressText();
        String[] parts = progress.split("/");
        return Integer.parseInt(parts[0].trim());
    }

    // Question Methods
    @Step("Check if question is displayed")
    public boolean isQuestionDisplayed() {
        return seleniumUtils.isElementDisplayed(questionText);
    }

    @Step("Get current question text")
    public String getCurrentQuestionText() {
        return seleniumUtils.getText(questionText);
    }

    @Step("Check if radio option '{option}' is displayed")
    public boolean isRadioOptionDisplayed(InventoryResponseOption option) {
        By optionLocator = By.xpath("//label[contains(@class, 'InventoryQuestionPage_likertOption') and contains(., '" + option.getText() + "')]");
        return seleniumUtils.isElementDisplayed(optionLocator);
    }

    @Step("Answer current question with option: {option}")
    public void answerCurrentQuestion(InventoryResponseOption option) {
        By optionLocator = By.xpath("//label[contains(@class, 'InventoryQuestionPage_likertOption') and contains(., '" + option.getText() + "')]");
        seleniumUtils.click(optionLocator);
    }

    @Step("Check if option '{option}' is selected")
    public boolean isOptionSelected(InventoryResponseOption option) {
        By optionLocator = By.xpath("//label[contains(@class, 'InventoryQuestionPage_likertOption') and contains(., '" + option.getText() + "')]");
        WebElement optionElement = driver.findElement(optionLocator);
        return optionElement.getAttribute("class").contains("selected") ||
               optionElement.getAttribute("class").contains("checked");
    }

    // Navigation Methods
    @Step("Check if Previous button is displayed")
    public boolean isPreviousButtonDisplayed() {
        return seleniumUtils.isElementDisplayed(previousButton);
    }

    @Step("Click Previous button")
    public void clickPreviousButton() {
        seleniumUtils.click(previousButton);
    }

    @Step("Check if Next button is displayed")
    public boolean isNextButtonDisplayed() {
        return seleniumUtils.isElementDisplayed(nextButton);
    }

    @Step("Check if Next button is enabled")
    public boolean isNextButtonEnabled() {
        return seleniumUtils.isElementEnabled(nextButton);
    }

    @Step("Click Next button")
    public void clickNextButton() {
        seleniumUtils.click(nextButton);
    }

    @Step("Check if Save and Exit button is displayed")
    public boolean isSaveAndExitButtonDisplayed() {
        return seleniumUtils.isElementDisplayed(saveAndExitButton);
    }

    @Step("Click Save and Exit button and handle popup")
    public void clickSaveAndExitAndHandlePopup() {
        seleniumUtils.click(saveAndExitButton);

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (seleniumUtils.isElementDisplayed(saveAndExitPopupButton)) {
            seleniumUtils.click(saveAndExitPopupButton);
        }
    }

    @Step("Check if Submit button is displayed")
    public boolean isSubmitButtonDisplayed() {
        return seleniumUtils.isElementDisplayed(submitButton);
    }

    @Step("Check if Submit button is enabled")
    public boolean isSubmitButtonEnabled() {
        return seleniumUtils.isElementEnabled(submitButton);
    }

    @Step("Click Submit button")
    public void clickSubmitButton() {
        seleniumUtils.click(submitButton);
    }

    // Sidebar Methods
    @Step("Get current question number from sidebar")
    public int getCurrentQuestionNumberFromSidebar() {
        WebElement current = driver.findElement(currentQuestion);
        return Integer.parseInt(current.getText().trim());
    }

    @Step("Get count of answered questions in sidebar")
    public int getSidebarAnsweredQuestionCount() {
        List<WebElement> answered = driver.findElements(answeredQuestions);
        return answered.size();
    }

    @Step("Get count of disabled questions in sidebar")
    public int getSidebarDisabledQuestionCount() {
        List<WebElement> disabled = driver.findElements(disabledQuestions);
        return disabled.size();
    }

    @Step("Check if question {questionNumber} is answered in sidebar")
    public boolean isQuestionAnsweredInSidebar(int questionNumber) {
        By questionLocator = By.xpath("//button[contains(@class, 'InventoryQuestionPage_answered') and text()='" + questionNumber + "']");
        return seleniumUtils.isElementDisplayed(questionLocator);
    }

    @Step("Check if question {questionNumber} has green check in sidebar")
    public boolean hasGreenCheckInSidebar(int questionNumber) {
        By questionLocator = By.xpath("//button[contains(@class, 'InventoryQuestionPage_answered') and text()='" + questionNumber + "']");
        return seleniumUtils.isElementDisplayed(questionLocator);
    }

    @Step("Check if question {questionNumber} has gray dot in sidebar")
    public boolean hasGrayDotInSidebar(int questionNumber) {
        By questionLocator = By.xpath("//button[contains(@class, 'InventoryQuestionPage_disabled') and text()='" + questionNumber + "']");
        return seleniumUtils.isElementDisplayed(questionLocator);
    }

    @Step("Wait for autosave ({seconds} seconds)")
    public void waitForAutosave(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Step("Reload page")
    public void reloadPage() {
        driver.navigate().refresh();
    }
}
