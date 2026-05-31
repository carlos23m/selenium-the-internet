/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * ABTestPage.java
 * ---------------
 * Page Object for the A/B Test page at /abtest.
 *
 * PURPOSE:
 *   Encapsulates heading and body text reads for a page whose content varies between
 *   two variants, demonstrating resilient assertion patterns for non-deterministic UI.
 *
 * NON-DETERMINISTIC CONTENT:
 *   The page alternates between two variants on each load:
 *     Variant A: heading = "A/B Test Control"
 *     Variant B: heading = "A/B Test Variation 1"
 *   The body text also changes slightly between variants.
 *
 *   Tests must not assert on the full heading string — that would fail 50% of the time.
 *   Instead, assert on the substring common to both variants ("A/B Test"), or assert
 *   that the heading is one of the two known values. This is the correct pattern for
 *   any UI element whose exact value is legitimately non-deterministic.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ABTestPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By heading     = By.tagName("h3");
    private final By description = By.cssSelector(".example p");

    public ABTestPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/abtest");
        wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
    }

    public String getHeadingText() {
        return driver.findElement(heading).getText();
    }

    public boolean headingIsOneOfKnownVariants() {
        String text = getHeadingText();
        return List.of("A/B Test Control", "A/B Test Variation 1").contains(text);
    }

    public String getDescriptionText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(description));
        return driver.findElement(description).getText();
    }
}
