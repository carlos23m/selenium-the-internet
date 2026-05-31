/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * DynamicControlsPage.java
 * ------------------------
 * Page Object for the Dynamic Controls page at /dynamic_controls.
 *
 * PURPOSE:
 *   Encapsulates two independent AJAX-driven interactions — removing/adding a checkbox
 *   and enabling/disabling a text input — so tests can assert on DOM presence and
 *   element state without managing timing manually.
 *
 * WAIT STRATEGIES:
 *   invisibilityOfElementLocated — polls until an element's CSS display/visibility
 *     hides it OR it is removed from the DOM entirely. Used here after "Remove".
 *   visibilityOfElementLocated — polls until a newly rendered element is on screen.
 *     Used here after "Add" and after "Enable"/"Disable" when the message appears.
 *   elementToBeClickable — used before interacting with the input to confirm it is
 *     both rendered and not disabled at the driver level.
 *
 * ELEMENT STATE:
 *   isEnabled() reflects the current interactive state of the input element (disabled
 *   attribute presence), not a visual style. This is the correct API for testing
 *   enabled/disabled behavior — getAttribute("disabled") is less reliable across browsers.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicControlsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // After re-add the checkbox may not always be in a div with id="checkbox",
    // so fall back to any checkbox input on the page.
    private final By checkbox            = By.cssSelector("#checkbox input, input[type='checkbox']");
    private final By checkboxToggleBtn   = By.cssSelector("#checkbox-example button");
    private final By textInput           = By.cssSelector("#input-example input");
    private final By inputToggleBtn      = By.cssSelector("#input-example button");
    private final By message             = By.id("message");

    // The re-add AJAX call on Heroku can take longer than 10 seconds under load.
    private final WebDriverWait longWait;

    public DynamicControlsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.longWait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/dynamic_controls");
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkboxToggleBtn));
    }

    public boolean isCheckboxPresent() {
        return !driver.findElements(checkbox).isEmpty();
    }

    public void clickRemoveOrAddCheckbox() {
        driver.findElement(checkboxToggleBtn).click();
    }

    public void waitForCheckboxToDisappear() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(checkbox));
    }

    public void waitForCheckboxToAppear() {
        // Wait for the toggle button text to revert to "Remove" — this is the most
        // reliable proxy for the AJAX add completing, because the button text changes
        // in the same server response that re-adds the checkbox DOM.
        longWait.until(ExpectedConditions.textToBe(checkboxToggleBtn, "Remove"));
    }

    public String getMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(message));
        return driver.findElement(message).getText();
    }

    public boolean isTextInputEnabled() {
        return driver.findElement(textInput).isEnabled();
    }

    public void clickEnableOrDisableInput() {
        driver.findElement(inputToggleBtn).click();
    }

    public void waitForInputToBeEnabled() {
        wait.until(ExpectedConditions.elementToBeClickable(textInput));
    }

    public void typeInInput(String text) {
        driver.findElement(textInput).sendKeys(text);
    }

    public String getInputValue() {
        return driver.findElement(textInput).getDomProperty("value");
    }
}
