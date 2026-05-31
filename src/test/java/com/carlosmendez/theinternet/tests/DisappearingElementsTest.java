/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * DisappearingElementsTest.java
 * -----------------------------
 * Test class for the Disappearing Elements feature at /disappearing_elements.
 *
 * COVERED SCENARIOS:
 *   1. "Home" nav item is always present (stable baseline)
 *   2. "About" nav item is always present (stable baseline)
 *   3. Nav item count is within the expected range [4, 6]
 *
 * DESIGN NOTE:
 *   Scenarios 1 and 2 assert on items that the application guarantees will always
 *   appear — failing either means the navigation itself is broken, not just the
 *   optional item. Scenario 3 brackets the acceptable count range to detect
 *   regressions (e.g., a nav item disappearing that should always be there) while
 *   tolerating the known non-deterministic optional item.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.DisappearingElementsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DisappearingElementsTest extends BaseTest {

    /**
     * STABLE ITEM — HOME: Asserts that "Home" is present in the nav on every load.
     * This is the correct way to test a dynamic page: anchor assertions to elements
     * the app guarantees are always present, not to the volatile optional item.
     */
    @Test
    public void homeNavItemIsAlwaysPresent() {
        DisappearingElementsPage page = new DisappearingElementsPage(driver());
        page.open();

        Assert.assertTrue(page.isNavItemPresent("Home"),
            "'Home' should always appear in the navigation regardless of page variant");
    }

    /**
     * STABLE ITEM — ABOUT: Same pattern as Home. Testing two stable items independently
     * ensures neither one is a coincidental pass — if the nav rendered only one item,
     * one of these would fail and reveal the regression.
     */
    @Test
    public void aboutNavItemIsAlwaysPresent() {
        DisappearingElementsPage page = new DisappearingElementsPage(driver());
        page.open();

        Assert.assertTrue(page.isNavItemPresent("About"),
            "'About' should always appear in the navigation regardless of page variant");
    }

    /**
     * COUNT RANGE: Asserts the nav item count is between 4 and 6 inclusive. The lower
     * bound catches regressions where stable items disappear; the upper bound catches
     * runaway rendering that adds unexpected items. Asserting exact equality would
     * fail on loads where the optional item appears.
     */
    @Test
    public void navItemCountIsWithinExpectedRange() {
        DisappearingElementsPage page = new DisappearingElementsPage(driver());
        page.open();

        int count = page.getNavItemCount();

        Assert.assertTrue(count >= 4 && count <= 6,
            "Nav item count should be between 4 and 6 — got: " + count);
    }
}
