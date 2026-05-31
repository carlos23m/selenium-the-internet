/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * InputsPage.java
 * ---------------
 * Page Object for the Inputs page at /inputs.
 *
 * PURPOSE:
 *   Encapsulates interactions with a numeric <input type="number"> field so tests
 *   can type values and use arrow key increments without raw Selenium calls.
 *
 * NUMBER INPUT BEHAVIOR:
 *   type="number" inputs accept sendKeys() for direct text entry and respond to
 *   Keys.ARROW_UP / Keys.ARROW_DOWN for step-based increment and decrement.
 *   The step defaults to 1 when not explicitly set on the element.
 *
 *   clear() is used before typing to ensure no prior value interferes, but note
 *   that on some browsers clear() on a number input may leave residual content —
 *   getDomProperty("value") reflects the browser's parsed numeric value, not the
 *   raw text, so it always returns a clean numeric string or empty string.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InputsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By numberInput = By.cssSelector("input[type='number']");

    public InputsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/inputs");
        wait.until(ExpectedConditions.visibilityOfElementLocated(numberInput));
    }

    public void typeNumber(String number) {
        WebElement input = driver.findElement(numberInput);
        input.clear();
        input.sendKeys(number);
    }

    public void incrementWithArrowKey(int times) {
        WebElement input = driver.findElement(numberInput);
        for (int i = 0; i < times; i++) {
            input.sendKeys(Keys.ARROW_UP);
        }
    }

    public void decrementWithArrowKey(int times) {
        WebElement input = driver.findElement(numberInput);
        for (int i = 0; i < times; i++) {
            input.sendKeys(Keys.ARROW_DOWN);
        }
    }

    public String getValue() {
        return driver.findElement(numberInput).getDomProperty("value");
    }
}
