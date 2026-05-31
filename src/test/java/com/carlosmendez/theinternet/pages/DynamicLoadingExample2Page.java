/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * DynamicLoadingExample2Page.java
 * --------------------------------
 * Page Object for Dynamic Loading Example 2 at /dynamic_loading/2.
 *
 * PURPOSE:
 *   Encapsulates the async loading workflow for example 2 so tests can assert on
 *   the revealed element without managing loading spinner waits directly.
 *
 * DIFFERENCE FROM EXAMPLE 1:
 *   Example 1 (/dynamic_loading/1): the target element exists in the DOM but is hidden
 *     (display:none) before clicking Start. The wait watches for it to become visible.
 *   Example 2 (/dynamic_loading/2): the target element does NOT exist in the DOM before
 *     clicking Start — it is rendered after the loading completes. The wait strategy is
 *     the same (spinner disappears, then element appears), which is why this is a
 *     valuable companion test: it proves the wait works for both the "hidden" and
 *     "not yet rendered" cases that are common in real single-page applications.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicLoadingExample2Page {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By startButton     = By.cssSelector("#start button");
    private final By loadingSpinner  = By.id("loading");
    private final By finishedElement = By.cssSelector("#finish h4");

    public DynamicLoadingExample2Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/dynamic_loading/2");
        wait.until(ExpectedConditions.visibilityOfElementLocated(startButton));
    }

    public void clickStart() {
        driver.findElement(startButton).click();
    }

    public String waitForAndGetFinishedText() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingSpinner));
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(finishedElement)
        ).getText();
    }
}
