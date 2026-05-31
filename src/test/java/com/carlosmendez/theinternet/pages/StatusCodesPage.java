/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * StatusCodesPage.java
 * --------------------
 * Page Object for the Status Codes page at /status_codes.
 *
 * PURPOSE:
 *   Encapsulates navigation to each status code sub-page and content verification so
 *   tests can assert response-level behavior without duplicating navigation logic.
 *
 * WHAT IS BEING TESTED:
 *   Selenium cannot directly read HTTP response status codes — it only sees the
 *   rendered page. This page provides a UI-level proxy: each link navigates to a page
 *   whose body text explicitly states the HTTP code returned (e.g., "This page returned
 *   a 200 status code"). Tests verify that the correct page was reached and renders
 *   the expected status code in its body, which confirms both the navigation and the
 *   server's response handling without network-level inspection tools.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StatusCodesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public StatusCodesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/status_codes");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("ul li a")));
    }

    public void clickStatusCode(int code) {
        By link = By.linkText(String.valueOf(code));
        wait.until(ExpectedConditions.visibilityOfElementLocated(link));
        driver.findElement(link).click();
    }

    public boolean pageBodyMentionsCode(int code) {
        // .example scopes to the content area, avoiding any <p> tags in the page header/nav
        By bodyText = By.cssSelector(".example p");
        wait.until(ExpectedConditions.visibilityOfElementLocated(bodyText));
        return driver.findElement(bodyText).getText().contains(String.valueOf(code));
    }

    public void goBack() {
        driver.navigate().back();
    }
}
