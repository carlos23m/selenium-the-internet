/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * DynamicLoadingTest.java
 * -----------------------
 * Test class for asynchronous content loading at /dynamic_loading/1.
 *
 * COVERED SCENARIO:
 *   A hidden element becomes visible after a loading spinner disappears.
 *   The test verifies that the revealed content matches the expected text.
 *
 * WHY THIS TEST MATTERS:
 *   Asynchronous loading is one of the most common sources of flakiness in
 *   Selenium suites. Juniors often "solve" this with Thread.sleep(), which
 *   makes tests slow, brittle, and non-deterministic across environments.
 *   This test demonstrates the correct approach:
 *
 *     1. Click the action that starts loading
 *     2. Wait for the loading INDICATOR to disappear (invisibilityOfElementLocated)
 *     3. Then wait for the target content to appear (visibilityOfElementLocated)
 *     4. Assert the content
 *
 *   This two-phase wait pattern (wait for loader OFF, wait for content ON)
 *   is the production-ready technique for any page that uses a spinner or
 *   skeleton loader while data is being fetched.
 *
 * EXTENDS BaseTest:
 *   Fresh driver per test — no shared state, safe for parallel execution.
 *
 * TIMEOUT CONTEXT:
 *   DynamicLoadingPage uses a 15-second WebDriverWait (configured in the
 *   Page Object) because the simulated delay on this page is ~5 seconds.
 *   The test itself sets no timeout — timeout policy lives in the Page Object.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.DynamicLoadingPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicLoadingTest extends BaseTest {

    /**
     * Verifies the full async loading cycle:
     *   open page → click Start → spinner appears → spinner disappears
     *   → hidden element becomes visible → assert its text
     *
     * The three-step call sequence (clickStart → waitForLoadingToFinish →
     * getFinishedText) mirrors how a real user experiences the feature and
     * makes the test easy to read and maintain.
     *
     * Expected text "Hello World!" is the exact string rendered by the page
     * after the loading delay completes.
     */
    @Test
    public void hiddenElementBecomesVisibleAfterLoading() {
        DynamicLoadingPage page = new DynamicLoadingPage(driver());
        page.openExample1();
        page.clickStart();

        // Wait for the spinner to disappear before attempting to read the result
        page.waitForLoadingToFinish();

        Assert.assertEquals(
            page.getFinishedText(),
            "Hello World!",
            "Hidden text should be revealed and match expected value after loading finishes"
        );
    }
}
