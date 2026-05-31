/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * NestedFramesTest.java
 * ---------------------
 * Test class for the Nested Frames feature at /nested_frames.
 *
 * COVERED SCENARIOS:
 *   1. Content inside the top-left nested frame reads "LEFT"
 *   2. Content inside the top-middle nested frame reads "MIDDLE"
 *   3. Content inside the bottom frame reads "BOTTOM"
 *   4. After all frame interactions, driver context is back on the main document
 *
 * WHY TEST EACH FRAME SEPARATELY:
 *   Each test starts from defaultContent() (fresh driver state), switches into the
 *   target frame path, reads, and returns. This ensures that a failure in one frame
 *   path does not pollute the driver context for subsequent tests — each is independently
 *   reproducible without relying on prior test ordering.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.NestedFramesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NestedFramesTest extends BaseTest {

    /**
     * TOP-LEFT FRAME: Switches into frame-top then frame-left and reads the body text.
     * Asserting "LEFT" confirms both the two-level frame switch and the content
     * of that specific frame. Failure here could mean the frame name changed or
     * the nested switch order was wrong.
     */
    @Test
    public void topLeftFrameContainsLeftText() {
        NestedFramesPage page = new NestedFramesPage(driver());
        page.open();

        Assert.assertEquals(page.getTopLeftFrameText(), "LEFT",
            "frame-left inside frame-top should contain the text 'LEFT'");
    }

    /**
     * TOP-MIDDLE FRAME: Switches into frame-top then frame-middle. Tests a different
     * nested path than the left frame — if the frame-middle name were wrong or its
     * content changed, only this test would catch it.
     */
    @Test
    public void topMiddleFrameContainsMiddleText() {
        NestedFramesPage page = new NestedFramesPage(driver());
        page.open();

        Assert.assertEquals(page.getTopMiddleFrameText(), "MIDDLE",
            "frame-middle inside frame-top should contain the text 'MIDDLE'");
    }

    /**
     * BOTTOM FRAME: Switches directly to frame-bottom from defaultContent — no nesting
     * required. This is a shallower switch than the top-level frames and tests a
     * different path through the frameset's navigation tree.
     */
    @Test
    public void bottomFrameContainsBottomText() {
        NestedFramesPage page = new NestedFramesPage(driver());
        page.open();

        Assert.assertEquals(page.getBottomFrameText(), "BOTTOM",
            "frame-bottom should contain the text 'BOTTOM'");
    }

    /**
     * CONTEXT RESTORATION: Switches into two frames, switches back, then verifies the
     * current URL. If defaultContent() were accidentally missing from the page object,
     * this getCurrentUrl() call would execute inside a frame and either return an empty
     * string or throw a WebDriverException.
     */
    @Test
    public void driverContextIsRestoredAfterFrameSwitching() {
        NestedFramesPage page = new NestedFramesPage(driver());
        page.open();
        page.getTopLeftFrameText();
        page.getBottomFrameText();

        Assert.assertTrue(driver().getCurrentUrl().contains("/nested_frames"),
            "Driver should be back on the main document after all frame interactions");
    }
}
