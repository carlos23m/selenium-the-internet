/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * ChallengingDomPage.java
 * -----------------------
 * Page Object for the Challenging DOM page at /challenging_dom.
 *
 * PURPOSE:
 *   Demonstrates resilient locator strategies on a page where button IDs regenerate
 *   on every click, making ID-based locators unreliable. Tests confirm that class-
 *   and text-based locators remain stable regardless of ID churn.
 *
 * THE CHALLENGE:
 *   Each click on any of the three colored buttons regenerates the IDs of all three.
 *   An automation engineer who writes By.id("edit-123abc") would get a StaleElement
 *   or NoSuchElement exception on the very next test run. The correct strategy is to
 *   locate elements by stable attributes: semantic class names or visible text.
 *
 * LOCATOR STRATEGY:
 *   - Edit button:    a.button (no additional modifier class)
 *   - Alert button:   a.button.alert
 *   - Success button: a.button.success
 *   These class combinations are application semantics — they control color and role,
 *   not identity, so the app has no reason to change them between renders.
 *
 * TABLE:
 *   The static data table below the buttons has a fixed row count and stable cell
 *   content. It demonstrates that even on a page designed to frustrate automation,
 *   well-chosen locators can reach reliable elements.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ChallengingDomPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By editButton  = By.cssSelector("a.button:not(.alert):not(.success)");
    private final By alertButton = By.cssSelector("a.button.alert");
    private final By tableRows   = By.cssSelector("table tbody tr");

    public ChallengingDomPage(WebDriver driver) {
        this.driver = driver;
        // 15 s to absorb Heroku cold-start latency on this page.
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/challenging_dom");
        wait.until(ExpectedConditions.visibilityOfElementLocated(editButton));
    }

    public String getEditButtonId() {
        return driver.findElement(editButton).getDomAttribute("id");
    }

    public String getAlertButtonId() {
        return driver.findElement(alertButton).getDomAttribute("id");
    }

    public void clickEditButton() {
        driver.findElement(editButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(editButton));
    }

    public void clickAlertButton() {
        driver.findElement(alertButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(alertButton));
    }

    public int getTableRowCount() {
        return driver.findElements(tableRows).size();
    }

    // 1-based row and column indices
    public String getCellText(int row, int col) {
        return driver.findElement(
            By.cssSelector("table tbody tr:nth-child(" + row + ") td:nth-child(" + col + ")")
        ).getText();
    }
}
