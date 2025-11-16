package com.coensio.pages;

import org.openqa.selenium.WebDriver;
import com.coensio.utils.SeleniumUtils;

/**
 * Base Page - All page objects extend from this class
 */
public class BasePage {

    protected WebDriver driver;
    protected SeleniumUtils seleniumUtils;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.seleniumUtils = new SeleniumUtils(driver);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void navigateToUrl(String url) {
        driver.get(url);
        seleniumUtils.waitForPageToLoad();
    }
}

