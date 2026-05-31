/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * DynamicLoadingExample2Test.java
 * --------------------------------
 * Test class for Dynamic Loading Example 2 at /dynamic_loading/2.
 *
 * COVERED SCENARIOS:
 *   1. The finish element is not present before clicking Start
 *   2. After clicking Start and waiting, the revealed element shows "Hello World!"
 *
 * CONTRAST WITH EXAMPLE 1:
 *   DynamicLoadingTest (example 1) waits for a hidden element to become visible.
 *   This test (example 2) waits for an element that does not yet exist in the DOM
 *   to be rendered and become visible. Both use the same wait strategy, proving
 *   that invisibilityOfElementLocated + visibilityOfElementLocated handles both cases.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.DynamicLoadingExample2Page;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicLoadingExample2Test extends BaseTest {

    /**
     * PRE-CLICK ABSENCE: Confirms the finish element does not exist in the DOM before
     * Start is clicked. This is the key difference from Example 1 where the element
     * is hidden — here it is entirely absent. This test validates that assumption and
     * guards against a future change that pre-renders the element.
     */
    @Test
    public void finishElementIsAbsentBeforeClickingStart() {
        DynamicLoadingExample2Page page = new DynamicLoadingExample2Page(driver());
        page.open();

        Assert.assertTrue(
            driver().findElements(By.cssSelector("#finish h4")).isEmpty(),
            "Finish element should not exist in the DOM before Start is clicked"
        );
    }

    /**
     * POST-LOAD CONTENT: Clicks Start, waits for the loading spinner to disappear and
     * the finish element to be rendered, then asserts the text is "Hello World!". The
     * wait chain (spinner invisible → finish visible) handles both fast and slow loading
     * without any hardcoded sleep.
     */
    @Test
    public void finishElementShowsHelloWorldAfterLoading() {
        DynamicLoadingExample2Page page = new DynamicLoadingExample2Page(driver());
        page.open();
        page.clickStart();

        Assert.assertEquals(
            page.waitForAndGetFinishedText(),
            "Hello World!",
            "Finish element should display 'Hello World!' after loading completes"
        );
    }
}
