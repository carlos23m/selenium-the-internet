/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * HoversTest.java
 * ---------------
 * Test class for the Hovers feature at /hovers.
 *
 * COVERED SCENARIOS:
 *   1. Hovering over figure 1 reveals a caption containing "user1"
 *   2. Hovering over figure 2 reveals a caption containing "user2"
 *   3. Hovering over figure 3 reveals a caption containing "user3"
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.HoversPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HoversTest extends BaseTest {

    /**
     * HOVER FIGURE 1: Moves the virtual mouse to the first avatar image and asserts
     * the revealed caption mentions "user1". Using contains() rather than equals()
     * tolerates the full caption format ("name: user1\nView profile") without coupling
     * the test to the exact multi-line label structure.
     */
    @Test
    public void hoveringOverFirstFigureRevealsCaptionForUser1() {
        HoversPage page = new HoversPage(driver());
        page.open();
        page.hoverOverFigure(0);

        Assert.assertTrue(
            page.getFigcaptionText(0).contains("user1"),
            "Caption for figure 1 should mention 'user1'"
        );
    }

    /**
     * HOVER FIGURE 2: Same pattern as figure 1. Each figure is tested independently
     * because the hover handler indexes into the correct figcaption by position —
     * if the indexing were off by one, only the per-figure tests would catch it.
     */
    @Test
    public void hoveringOverSecondFigureRevealsCaptionForUser2() {
        HoversPage page = new HoversPage(driver());
        page.open();
        page.hoverOverFigure(1);

        Assert.assertTrue(
            page.getFigcaptionText(1).contains("user2"),
            "Caption for figure 2 should mention 'user2'"
        );
    }

    /**
     * HOVER FIGURE 3: Third and final figure. Tests all three rather than just one
     * because each calls a distinct element index — a broken nth-child selector
     * would fail on a specific figure rather than all of them uniformly.
     */
    @Test
    public void hoveringOverThirdFigureRevealsCaptionForUser3() {
        HoversPage page = new HoversPage(driver());
        page.open();
        page.hoverOverFigure(2);

        Assert.assertTrue(
            page.getFigcaptionText(2).contains("user3"),
            "Caption for figure 3 should mention 'user3'"
        );
    }
}
