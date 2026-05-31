/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * FramesTest.java
 * ---------------
 * Test class for the iFrame feature at /iframe.
 *
 * COVERED SCENARIOS:
 *   1. Default text inside the TinyMCE iframe matches the expected placeholder
 *   2. Text typed into the iframe editor can be read back correctly
 *   3. After interacting with the iframe, the driver context is back on the main page
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.FramesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FramesTest extends BaseTest {

    /**
     * DEFAULT CONTENT: Reads the TinyMCE editor body without modifying it to confirm
     * the default placeholder text is present. This validates that the iframe switched
     * successfully and that the editor's initial state is what the app intends.
     */
    @Test
    public void iframeContainsDefaultPlaceholderText() {
        FramesPage page = new FramesPage(driver());
        page.open();

        Assert.assertEquals(
            page.getEditorText(),
            "Your content goes here.",
            "TinyMCE iframe should display the default placeholder text on load"
        );
    }

    /**
     * WRITE AND READ: Clears the editor via JavaScript and types new text, then reads
     * it back to confirm the edit took effect. If the iframe context was not correctly
     * entered, sendKeys would target the wrong document and getText would return stale content.
     */
    @Test
    public void textTypedIntoIframeCanBeReadBack() {
        FramesPage page = new FramesPage(driver());
        page.open();
        page.setEditorText("Hello from inside the iframe");

        Assert.assertEquals(
            page.getEditorText(),
            "Hello from inside the iframe",
            "Editor should contain the text that was typed into it"
        );
    }

    /**
     * CONTEXT RESTORATION: Verifies that the driver's browsing context is back on the
     * main document after all iframe interactions. This is the most common iframe bug:
     * a missing switchTo().defaultContent() causes all subsequent driver calls to fail
     * with NoSuchElementException because they search inside the frame instead of the page.
     */
    @Test
    public void driverContextIsRestoredAfterIframeInteraction() {
        FramesPage page = new FramesPage(driver());
        page.open();
        page.setEditorText("Context check");

        Assert.assertTrue(
            driver().getCurrentUrl().contains("/iframe"),
            "Driver should be back on the main page context after iframe interaction"
        );
    }
}
