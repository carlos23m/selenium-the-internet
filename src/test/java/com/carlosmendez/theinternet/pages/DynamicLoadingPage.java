/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * DynamicLoadingPage.java
 * -----------------------
 * Page Object for the Dynamic Loading page at /dynamic_loading/1.
 *
 * PURPOSE:
 *   Demonstrates how to handle asynchronous content — one of the most common
 *   real-world automation challenges. Modern web apps frequently show loading
 *   spinners while data is being fetched; this page simulates that pattern.
 *
 * HOW THE PAGE WORKS (Example 1):
 *   1. The page loads with a "Hello World!" paragraph hidden via CSS (display:none).
 *   2. User clicks the Start button.
 *   3. A loading spinner (#loading) appears while a delay is simulated.
 *   4. The spinner disappears and the hidden paragraph becomes visible.
 *   The goal is to wait for step 4 reliably without hardcoded sleep times.
 *
 * KEY WAIT STRATEGY — invisibilityOfElementLocated:
 *   Most automation guides teach waiting for something to APPEAR. Equally
 *   important is waiting for something to DISAPPEAR — specifically a loading
 *   indicator. invisibilityOfElementLocated() returns true when the element
 *   either becomes invisible (display:none, opacity:0) or is removed from the DOM.
 *   This correctly handles both "hide the spinner" and "remove the spinner" patterns.
 *
 * WHY NOT Thread.sleep():
 *   A fixed sleep (e.g., Thread.sleep(5000)) would either be too short on a slow
 *   network (causing a flaky test) or too long on a fast one (wasting CI time).
 *   Polling with WebDriverWait adapts to actual page speed — it resolves the
 *   moment the condition is met and only throws TimeoutException if it never is.
 *
 * TIMEOUT — 15 seconds:
 *   The dynamic loading simulation on this page takes approximately 5 seconds.
 *   15 seconds gives a safe margin for slow CI runners and network variance
 *   without making failures wait an unreasonably long time.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicLoadingPage {

    private final WebDriver driver;

    // Extended timeout because the page simulates a multi-second loading delay
    private final WebDriverWait wait;

    // --- Locators ---
    // #start contains the button that triggers the loading sequence
    private final By startButton      = By.cssSelector("#start button");

    // #finish contains the h4 with the text that appears after loading completes
    private final By finishedText     = By.cssSelector("#finish h4");

    // #loading is the spinner overlay shown while content is loading
    private final By loadingIndicator = By.id("loading");

    /**
     * @param driver Active WebDriver session passed in from BaseTest
     */
    public DynamicLoadingPage(WebDriver driver) {
        this.driver = driver;
        // 15-second ceiling — generous enough for slow environments but bounded
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Navigates to Dynamic Loading Example 1.
     * Example 1: element is already in the DOM but hidden via CSS.
     * Example 2 (not covered here): element is added to the DOM after loading.
     * Both require the same wait strategy, but Example 1 is sufficient to
     * demonstrate the invisibility-wait pattern.
     */
    public void openExample1() {
        driver.get(BaseTest.BASE_URL + "/dynamic_loading/1");
    }

    /**
     * Clicks the Start button to begin the simulated loading sequence.
     * After this click, the loading spinner appears and the content remains hidden.
     */
    public void clickStart() {
        driver.findElement(startButton).click();
    }

    /**
     * Waits until the loading spinner (#loading) is no longer visible.
     * This is the key synchronization point: do not attempt to read the finished
     * text until we know the loading phase is complete.
     *
     * invisibilityOfElementLocated polls every 500ms (Selenium default) until:
     *   - The element's CSS display/visibility makes it invisible, OR
     *   - The element is removed from the DOM entirely, OR
     *   - The timeout (15s) is exceeded → TimeoutException is thrown
     */
    public void waitForLoadingToFinish() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingIndicator));
    }

    /**
     * Reads the text that appears inside #finish after loading completes.
     * An additional visibilityOfElementLocated wait is applied here as a safety
     * net: even after the spinner disappears, the browser may need a render cycle
     * before the #finish element's text is accessible.
     *
     * @return The revealed text (expected: "Hello World!")
     */
    public String getFinishedText() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(finishedText)
        ).getText();
    }
}
