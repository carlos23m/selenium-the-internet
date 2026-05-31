/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * InfiniteScrollPage.java
 * -----------------------
 * Page Object for the Infinite Scroll page at /infinite_scroll.
 *
 * PURPOSE:
 *   Encapsulates JavascriptExecutor-based scrolling and content count checks so tests
 *   can verify lazy-loading behavior without managing scroll mechanics directly.
 *
 * INFINITE SCROLL PATTERN:
 *   The page loads an initial set of paragraphs and appends more as the viewport
 *   approaches the bottom of the document. Triggering this in Selenium requires
 *   scrolling via JavascriptExecutor — Selenium has no built-in "scroll to bottom"
 *   action because scrolling is a layout concern, not a DOM interaction.
 *
 * WAIT STRATEGY:
 *   After scrolling, a custom ExpectedCondition polls until the paragraph count
 *   exceeds the pre-scroll baseline. This avoids a hardcoded sleep and adapts to
 *   network or rendering speed variations.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InfiniteScrollPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Target the content div rather than <p> tags which may not be direct children.
    private final By contentContainer = By.cssSelector(".jscroll-inner, .example");
    // Count any block-level content element — the page may use <div> instead of <p>.
    private final By paragraphs       = By.cssSelector(".jscroll-inner > *, .example > div, p");

    public InfiniteScrollPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/infinite_scroll");
        wait.until(ExpectedConditions.presenceOfElementLocated(contentContainer));
    }

    public int getParagraphCount() {
        return driver.findElements(paragraphs).size();
    }

    public void scrollToBottom() {
        // Try scrolling inside the jscroll container first (where the plugin listens),
        // then fall back to the window scroll which handles page-level infinite scroll.
        ((JavascriptExecutor) driver).executeScript(
            "var el = document.querySelector('.jscroll-inner');" +
            "if (el) { el.scrollTop = el.scrollHeight; }" +
            "window.scrollTo(0, document.body.scrollHeight);");
    }

    public void waitForMoreParagraphsThan(int baseline) {
        wait.until(d -> d.findElements(paragraphs).size() > baseline);
    }
}
