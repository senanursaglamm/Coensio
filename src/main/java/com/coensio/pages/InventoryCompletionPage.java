package com.coensio.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for Inventory Completion Screen
 * Displays success message, completion date/time, and evaluation status
 */
public class InventoryCompletionPage extends BasePage {

    // Locators
    private final By successMessage = By.xpath("//*[contains(text(), 'Envanteri Başarıyla Tamamladınız')]");
    private final By completionDateTime = By.xpath("//*[contains(@class, 'completion-date') or contains(@class, 'date-time')]");
    private final By evaluationMessage = By.xpath("//*[contains(text(), 'Sonuçlarınız değerlendiriliyor')]");
    private final By npsSection = By.xpath("//*[contains(@class, 'nps') or contains(text(), 'NPS')]");
    private final By autoApplyCTA = By.xpath("//*[contains(text(), 'Auto-apply') or contains(@class, 'auto-apply')]");

    public InventoryCompletionPage(WebDriver driver) {
        super(driver);
    }

    // Success Message Methods
    @Step("Check if success message is displayed")
    public boolean isSuccessMessageDisplayed() {
        return seleniumUtils.isElementDisplayed(successMessage);
    }

    @Step("Get success message text")
    public String getSuccessMessage() {
        return seleniumUtils.getText(successMessage);
    }

    // Completion Date/Time Methods
    @Step("Check if completion date and time is displayed")
    public boolean isCompletionDateTimeDisplayed() {
        return seleniumUtils.isElementDisplayed(completionDateTime);
    }

    @Step("Get completion date and time")
    public String getCompletionDateTime() {
        return seleniumUtils.getText(completionDateTime);
    }

    // Evaluation Message Methods
    @Step("Check if evaluation message is displayed")
    public boolean isEvaluationMessageDisplayed() {
        return seleniumUtils.isElementDisplayed(evaluationMessage);
    }

    @Step("Get evaluation message text")
    public String getEvaluationMessage() {
        return seleniumUtils.getText(evaluationMessage);
    }

    // NPS Section Methods
    @Step("Check if NPS section is displayed")
    public boolean isNpsSectionDisplayed() {
        return seleniumUtils.isElementDisplayed(npsSection);
    }

    // Auto-apply CTA Methods
    @Step("Check if Auto-apply CTA is displayed")
    public boolean isAutoApplyCTADisplayed() {
        return seleniumUtils.isElementDisplayed(autoApplyCTA);
    }

    // Comprehensive validation
    @Step("Verify completion page is displayed")
    public boolean isCompletionPageDisplayed() {
        return isSuccessMessageDisplayed() ||
               isEvaluationMessageDisplayed() ||
               getCurrentUrl().contains("completed");
    }
}

