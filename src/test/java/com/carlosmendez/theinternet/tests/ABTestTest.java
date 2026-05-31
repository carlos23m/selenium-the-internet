/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * ABTestTest.java
 * ---------------
 * Test class for the A/B Test feature at /abtest.
 *
 * COVERED SCENARIOS:
 *   1. Page heading contains the stable substring "A/B Test" regardless of variant
 *   2. Page heading is exactly one of the two known variant strings
 *   3. Description text is present and non-empty
 *
 * RESILIENT ASSERTION PATTERN:
 *   Scenario 1 uses contains() — safe for any variant.
 *   Scenario 2 uses the page object's headingIsOneOfKnownVariants() — documents the
 *   complete set of expected values and fails if the app starts returning a third
 *   variant we haven't accounted for. Both forms of assertion have value here.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.ABTestPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ABTestTest extends BaseTest {

    /**
     * PARTIAL MATCH: Uses contains("A/B Test") so the assertion passes regardless of
     * which variant is served. This is the recommended pattern for any UI content
     * that is legitimately non-deterministic — assert on the stable semantic core,
     * not the full variant-specific string.
     */
    @Test
    public void headingContainsStableABTestSubstring() {
        ABTestPage page = new ABTestPage(driver());
        page.open();

        Assert.assertTrue(page.getHeadingText().contains("A/B Test"),
            "Heading should contain 'A/B Test' regardless of which variant is served");
    }

    /**
     * EXHAUSTIVE VARIANT CHECK: Asserts the heading is one of exactly two known values.
     * This is stricter than the substring test — it would fail if a third variant were
     * introduced, alerting the team that the documented variant set needs updating.
     * Both this test and the substring test serve complementary purposes.
     */
    @Test
    public void headingIsOneOfKnownVariants() {
        ABTestPage page = new ABTestPage(driver());
        page.open();

        Assert.assertTrue(page.headingIsOneOfKnownVariants(),
            "Heading should be either 'A/B Test Control' or 'A/B Test Variation 1'");
    }

    /**
     * DESCRIPTION PRESENCE: Confirms the paragraph below the heading has content.
     * A non-empty description proves the page body rendered correctly for whichever
     * variant was selected — an empty element would indicate a template rendering failure.
     */
    @Test
    public void descriptionTextIsPresent() {
        ABTestPage page = new ABTestPage(driver());
        page.open();

        Assert.assertFalse(page.getDescriptionText().trim().isEmpty(),
            "Description paragraph should contain non-empty text");
    }
}
