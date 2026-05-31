/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * AlertsPage.java
 * ---------------
 * Page Object for the JavaScript Alerts page at /javascript_alerts.
 *
 * PURPOSE:
 *   Encapsulates all interactions with native browser alert dialogs so that
 *   test classes can work at a behavioral level ("dismiss the confirm dialog")
 *   rather than dealing with Selenium's Alert API directly.
 *
 * WHY ALERTS ARE DIFFERENT FROM REGULAR ELEMENTS:
 *   JavaScript alerts (alert, confirm, prompt) are NOT part of the HTML DOM.
 *   They are native OS-level dialogs rendered by the browser. Standard locators
 *   like By.id or By.cssSelector cannot find them. Selenium provides a dedicated
 *   Alert interface accessed via driver.switchTo().alert(), which this class
 *   wraps with explicit waits for safety.
 *
 * THREE ALERT TYPES covered here:
 *   1. alert()   — informational only, single OK button → accept()
 *   2. confirm() — OK or Cancel buttons → accept() or dismiss()
 *   3. prompt()  — text input + OK/Cancel → sendKeys() then accept() or dismiss()
 *
 * RESULT TEXT:
 *   After each alert interaction, the page writes the outcome into a #result
 *   element (e.g., "You successfully clicked an alert"). This is what tests
 *   assert against to verify the correct dialog was triggered and handled.
 *
 * LOCATOR STRATEGY:
 *   The three trigger buttons are selected by their onclick attribute value
 *   (button[onclick='jsAlert()'], etc.). This is more explicit than a positional
 *   selector like nth-child() and won't break if the page adds more buttons.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // --- Locators ---
    // Each button is identified by its onclick handler — stable and semantically clear
    private final By jsAlertButton   = By.cssSelector("button[onclick='jsAlert()']");
    private final By jsConfirmButton = By.cssSelector("button[onclick='jsConfirm()']");
    private final By jsPromptButton  = By.cssSelector("button[onclick='jsPrompt()']");

    // Element that displays the result text after each alert is handled
    private final By resultText = By.id("result");

    /**
     * @param driver Active WebDriver session passed in from BaseTest
     */
    public AlertsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Navigates directly to the JavaScript Alerts page.
     * No readiness wait needed here — the buttons are synchronously rendered.
     */
    public void open() {
        driver.get(BaseTest.BASE_URL + "/javascript_alerts");
    }

    /**
     * Clicks the "JS Alert" button, waits for the native alert dialog to appear,
     * then accepts it (equivalent to clicking OK).
     *
     * ExpectedConditions.alertIsPresent() polls until the browser has an active
     * dialog — prevents a NoAlertPresentException if the dialog is slow to open.
     */
    public void triggerJsAlertAndAccept() {
        driver.findElement(jsAlertButton).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept(); // Clicks the OK button on the native dialog
    }

    /**
     * Clicks the "JS Confirm" button, waits for the confirm dialog, then
     * dismisses it (equivalent to clicking Cancel).
     *
     * dismiss() is the method that simulates the Cancel/Close action.
     * On a simple alert() dialog, dismiss() behaves the same as accept().
     * The distinction matters on confirm() and prompt() dialogs.
     */
    public void triggerJsConfirmAndDismiss() {
        driver.findElement(jsConfirmButton).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss(); // Clicks the Cancel button — records "You clicked: Cancel"
    }

    /**
     * Clicks the "JS Prompt" button, waits for the prompt dialog, types the
     * provided text into the input field, then accepts it.
     *
     * alert.sendKeys() types into the prompt's text field — this is NOT the same
     * as WebElement.sendKeys(). The Alert interface has its own method for this
     * because the input is part of the native dialog, not the HTML DOM.
     *
     * @param text The string to enter into the prompt input
     */
    public void triggerJsPromptAndEnterText(String text) {
        driver.findElement(jsPromptButton).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text); // Types into the native prompt input field
        alert.accept();       // Confirms the dialog — records "You entered: <text>"
    }

    /**
     * Returns the current text of the result paragraph shown after each interaction.
     *
     * @return Result string (e.g., "You successfully clicked an alert")
     */
    public String getResultText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(resultText)).getText();
    }
}
