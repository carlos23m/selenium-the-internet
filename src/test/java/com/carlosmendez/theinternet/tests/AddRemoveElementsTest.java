/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * AddRemoveElementsTest.java
 * --------------------------
 * Test class for the Add/Remove Elements feature at /add_remove_elements.
 *
 * COVERED SCENARIOS:
 *   1. No delete buttons exist on page load
 *   2. Each "Add Element" click adds exactly one Delete button
 *   3. Clicking a Delete button removes it, reducing the count by one
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.AddRemoveElementsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddRemoveElementsTest extends BaseTest {

    /**
     * BASELINE: Verifies the page starts with zero Delete buttons. Without this
     * check, a pre-existing Delete button could make the add-count test pass
     * accidentally (e.g., expected 3, got 1 pre-existing + 2 added = 3).
     */
    @Test
    public void noDeleteButtonsExistOnLoad() {
        AddRemoveElementsPage page = new AddRemoveElementsPage(driver());
        page.open();

        Assert.assertEquals(page.getDeleteButtonCount(), 0,
            "No Delete buttons should be present before adding any elements");
    }

    /**
     * ADD PATH: Verifies that three consecutive "Add Element" clicks each produce
     * exactly one Delete button — confirming the click handler appends one node per
     * invocation and does not batch or skip additions.
     */
    @Test
    public void addingElementsIncreasesDeleteButtonCount() {
        AddRemoveElementsPage page = new AddRemoveElementsPage(driver());
        page.open();
        page.clickAddElement();
        page.clickAddElement();
        page.clickAddElement();

        Assert.assertEquals(page.getDeleteButtonCount(), 3,
            "Three Add clicks should produce three Delete buttons");
    }

    /**
     * REMOVE PATH: Verifies that clicking the first Delete button reduces the count
     * by exactly one. Starting with 2 (not 1) means a count of 1 in the assertion
     * is unambiguous — it could not be explained by a no-op or a double-remove.
     */
    @Test
    public void removingElementDecreasesDeleteButtonCount() {
        AddRemoveElementsPage page = new AddRemoveElementsPage(driver());
        page.open();
        page.clickAddElement();
        page.clickAddElement();

        page.clickFirstDeleteButton();

        Assert.assertEquals(page.getDeleteButtonCount(), 1,
            "One Delete click should reduce the count from 2 to 1");
    }
}
