/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * NestedFramesPage.java
 * ---------------------
 * Page Object for the Nested Frames page at /nested_frames.
 *
 * PURPOSE:
 *   Encapsulates nested frame navigation so tests can read content from any frame
 *   without managing switchTo() chains directly, and without risking a forgotten
 *   defaultContent() that bleeds into subsequent tests.
 *
 * FRAMESET vs IFRAME:
 *   /nested_frames uses an HTML <frameset> — the older multi-pane layout mechanism.
 *   Unlike <iframe>, a frameset splits the entire viewport; there is no <body> at
 *   the top document level. Frames are accessed the same way as iframes in Selenium
 *   (switchTo().frame(name)), but the nesting is deeper: to reach frame-left you
 *   must first enter frame-top, then enter frame-left from within it.
 *
 * ALWAYS CALL defaultContent() AFTER READING:
 *   Every public method here returns to defaultContent() before returning.
 *   This ensures the driver's browsing context is always predictable for the caller,
 *   and prevents one test's frame state from leaking into the next test.
 *
 * FRAME NAMES (from the frameset src):
 *   Top-level: frame-top, frame-bottom
 *   Inside frame-top: frame-left, frame-middle, frame-right
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NestedFramesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public NestedFramesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/nested_frames");
        // Confirm the frameset loaded by verifying frame-bottom is available
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame-bottom"));
        driver.switchTo().defaultContent();
    }

    public String getTopLeftFrameText() {
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-left");
        String text = driver.findElement(By.tagName("body")).getText();
        driver.switchTo().defaultContent();
        return text;
    }

    public String getTopMiddleFrameText() {
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-middle");
        String text = driver.findElement(By.tagName("body")).getText();
        driver.switchTo().defaultContent();
        return text;
    }

    public String getTopRightFrameText() {
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-right");
        String text = driver.findElement(By.tagName("body")).getText();
        driver.switchTo().defaultContent();
        return text;
    }

    public String getBottomFrameText() {
        driver.switchTo().frame("frame-bottom");
        String text = driver.findElement(By.tagName("body")).getText();
        driver.switchTo().defaultContent();
        return text;
    }
}
