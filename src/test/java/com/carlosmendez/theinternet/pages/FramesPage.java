/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * FramesPage.java
 * ---------------
 * Page Object for the iFrame page at /iframe.
 *
 * PURPOSE:
 *   Encapsulates iframe context switching and TinyMCE editor interactions so tests
 *   can read and modify iframe content without managing driver context manually.
 *
 * IFRAME CONTEXT:
 *   An iframe is a separate browsing context. All driver.findElement() calls only
 *   search within the currently active context. To interact with content inside an
 *   iframe, you must first switch the driver's context into it with switchTo().frame(),
 *   then switch back to the top-level document with switchTo().defaultContent() when done.
 *   Forgetting to switch back is the most common iframe-related bug in Selenium suites.
 *
 * TINYMCE INITIALIZATION WAIT:
 *   TinyMCE loads asynchronously — the iframe body is rendered immediately but the
 *   editor's content model (including its default text) is populated after a brief
 *   JavaScript initialization phase. Reading the body too early returns an empty string.
 *   getEditorText() waits for the body to contain non-empty text before reading it,
 *   which prevents a race condition that caused intermittent empty-string reads.
 *
 * SETEDITORTEXT — TinyMCE API:
 *   TinyMCE intercepts keyboard events and may restore previous content after a raw
 *   Ctrl+A+type sequence. Calling tinymce.activeEditor.setContent() from the main
 *   document context updates both the editor model and the iframe DOM simultaneously,
 *   which is the only reliable way to change the content and have getText() confirm it.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FramesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By iframeLocator = By.tagName("iframe");
    private final By editorBody    = By.id("tinymce");

    public FramesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/iframe");
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframeLocator));
        // Wait for TinyMCE to finish initializing — body is present immediately but
        // content is populated asynchronously; reading too early returns empty string.
        wait.until(d -> !d.findElement(editorBody).getText().isEmpty());
        driver.switchTo().defaultContent();
    }

    public void switchToIframe() {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframeLocator));
    }

    public String getEditorText() {
        switchToIframe();
        // Wait for content to be non-empty before reading, guarding against async init.
        wait.until(d -> !d.findElement(editorBody).getText().isEmpty());
        String text = driver.findElement(editorBody).getText();
        driver.switchTo().defaultContent();
        return text;
    }

    public void setEditorText(String newText) {
        // Call TinyMCE's JS API from the main document — this updates both the editor
        // model and the iframe DOM, so getEditorText() reads back the correct value.
        // Wait until tinymce.activeEditor is ready before calling setContent.
        wait.until(d -> (Boolean) ((JavascriptExecutor) d).executeScript(
                "return typeof tinymce !== 'undefined' && tinymce.activeEditor != null;"));
        ((JavascriptExecutor) driver).executeScript(
                "tinymce.activeEditor.setContent(arguments[0]);", newText);
    }
}
