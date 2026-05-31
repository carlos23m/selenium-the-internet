/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * ContextMenuTest.java
 * --------------------
 * Test class for the Context Menu feature at /context_menu.
 *
 * COVERED SCENARIOS:
 *   1. Right-clicking the hot spot triggers a JS alert with the expected message
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.ContextMenuPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContextMenuTest extends BaseTest {

    /**
     * RIGHT-CLICK: Verifies that Actions.contextClick() on the hot spot element fires
     * the page's right-click handler and produces a native JS alert with the expected
     * message. The alert must be accepted at the end — leaving an unhandled alert
     * between tests causes WebDriverException on the next driver call.
     */
    @Test
    public void rightClickOnHotSpotShowsContextMenuAlert() {
        ContextMenuPage page = new ContextMenuPage(driver());
        page.open();
        page.rightClickHotSpot();

        Assert.assertEquals(
            page.getAlertText(),
            "You selected a context menu",
            "Right-click alert should display the context menu selection message"
        );

        page.acceptAlert();
    }
}
