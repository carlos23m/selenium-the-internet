/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * FloatingMenuTest.java
 * ---------------------
 * Test class for the Floating Menu feature at /floating_menu.
 *
 * COVERED SCENARIOS:
 *   1. The navigation menu is visible on initial page load
 *   2. After scrolling 1500px down, the menu is still visible (position:fixed behavior)
 *   3. The menu contains at least one link
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.FloatingMenuPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FloatingMenuTest extends BaseTest {

    /**
     * INITIAL VISIBILITY: Confirms the menu is visible before any scroll. This baseline
     * test guards against the menu being hidden on load (e.g., a CSS animation that
     * starts invisible), which would make the post-scroll visibility test meaningless.
     */
    @Test
    public void menuIsVisibleOnLoad() {
        FloatingMenuPage page = new FloatingMenuPage(driver());
        page.open();

        Assert.assertTrue(page.isMenuVisible(),
            "Navigation menu should be visible before any scrolling");
    }

    /**
     * FIXED POSITION: Scrolls 1500px (well past the viewport height of 1080px set in
     * BaseTest) and asserts the menu is still visible. This is the primary behavioral
     * test — it would fail if the menu's CSS position were changed from "fixed" to
     * "absolute" or "relative", causing it to scroll out of view.
     */
    @Test
    public void menuRemainsVisibleAfterScrollingDown() {
        FloatingMenuPage page = new FloatingMenuPage(driver());
        page.open();
        page.scrollDown(1500);

        Assert.assertTrue(page.isMenuVisible(),
            "Fixed-position menu should still be visible after scrolling 1500px down");
    }

    /**
     * LINK PRESENCE: Confirms the menu has at least one navigation link. An empty menu
     * div (e.g., links stripped by a template error) would still pass visibility checks
     * but be functionally useless — this test catches that regression.
     */
    @Test
    public void menuContainsNavigationLinks() {
        FloatingMenuPage page = new FloatingMenuPage(driver());
        page.open();

        Assert.assertFalse(page.getMenuLinkTexts().isEmpty(),
            "Navigation menu should contain at least one link");
    }
}
