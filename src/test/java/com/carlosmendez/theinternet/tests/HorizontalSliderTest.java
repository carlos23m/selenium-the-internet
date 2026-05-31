/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * HorizontalSliderTest.java
 * -------------------------
 * Test class for the Horizontal Slider feature at /horizontal_slider.
 *
 * COVERED SCENARIOS:
 *   1. Default slider value is "0" on page load
 *   2. Moving right 4 steps (step size 0.5) sets the displayed value to "2"
 *   3. Moving right then left returns the slider to the starting value
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.HorizontalSliderPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HorizontalSliderTest extends BaseTest {

    /**
     * DEFAULT STATE: Verifies the slider display shows "0" before any key presses.
     * This baseline matters because if the slider had a non-zero default, the
     * post-movement assertions would be relative to the wrong starting position.
     */
    @Test
    public void sliderDefaultValueIsZero() {
        HorizontalSliderPage page = new HorizontalSliderPage(driver());
        page.open();

        Assert.assertEquals(page.getDisplayedValue(), "0",
            "Slider display should show '0' before any interaction");
    }

    /**
     * MOVE RIGHT: Presses ARROW_RIGHT 4 times on the jQuery UI slider handle.
     * Step size is 0.5, so 4 × 0.5 = 2.0. Arrow keys are sent to .ui-slider-handle
     * (not the hidden input), which is the element jQuery UI's key handler listens on.
     */
    @Test
    public void movingRightFourStepsDisplaysValueTwo() {
        HorizontalSliderPage page = new HorizontalSliderPage(driver());
        page.open();
        page.moveRight(4);

        Assert.assertEquals(page.getDisplayedValue(), "2",
            "4 right-arrow presses at step 0.5 should display value '2'");
    }

    /**
     * ROUND TRIP: Slides right then left by equal steps and asserts the value returns
     * to "0". Verifies that ARROW_LEFT correctly decrements by the same step size,
     * and that the display stays in sync with both directions of movement.
     */
    @Test
    public void movingRightThenLeftRestoresOriginalValue() {
        HorizontalSliderPage page = new HorizontalSliderPage(driver());
        page.open();
        page.moveRight(4);
        page.moveLeft(4);

        Assert.assertEquals(page.getDisplayedValue(), "0",
            "Sliding right then left by equal steps should return to '0'");
    }
}
