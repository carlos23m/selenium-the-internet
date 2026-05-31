/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * CheckboxesTest.java
 * -------------------
 * Test class for the Checkboxes feature at /checkboxes.
 *
 * COVERED SCENARIOS:
 *   1. Default state  — checkbox 1 is unchecked, checkbox 2 is checked on page load
 *   2. Toggle on      — clicking unchecked checkbox 1 makes it checked
 *   3. Toggle off     — clicking checked checkbox 2 makes it unchecked
 *
 * WHY TEST DEFAULT STATE:
 *   If the application changes the initial checkbox state (a regression), the first
 *   test catches it immediately without requiring a toggle. It also serves as a
 *   baseline that validates the other tests' starting assumptions.
 *
 * DESIGN PRINCIPLES:
 *   Each test opens the page fresh so the initial state is always the server-rendered
 *   default — no test depends on the outcome of a previous test's toggle action.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.CheckboxesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckboxesTest extends BaseTest {

    /**
     * DEFAULT STATE: Verifies that checkbox 1 starts unchecked and checkbox 2 starts
     * checked — the server-rendered initial state. Two assertions in one test are
     * justified here because they describe a single atomic state, not two separate behaviors.
     * If they were split, each test would open the page and verify only one checkbox,
     * doubling the setup cost with no diagnostic benefit.
     */
    @Test
    public void checkboxesHaveCorrectDefaultState() {
        CheckboxesPage checkboxesPage = new CheckboxesPage(driver());
        checkboxesPage.open();

        Assert.assertFalse(
            checkboxesPage.isCheckbox1Checked(),
            "Checkbox 1 should be unchecked by default"
        );
        Assert.assertTrue(
            checkboxesPage.isCheckbox2Checked(),
            "Checkbox 2 should be checked by default"
        );
    }

    /**
     * TOGGLE ON: Verifies that clicking an unchecked checkbox changes isSelected()
     * to true. Tests the checkbox-enable path specifically, since check and uncheck
     * are distinct DOM state transitions that could break independently.
     */
    @Test
    public void clickingUncheckedCheckboxChecksIt() {
        CheckboxesPage checkboxesPage = new CheckboxesPage(driver());
        checkboxesPage.open();
        checkboxesPage.toggleCheckbox1();

        Assert.assertTrue(
            checkboxesPage.isCheckbox1Checked(),
            "Checkbox 1 should be checked after clicking it"
        );
    }

    /**
     * TOGGLE OFF: Verifies that clicking an already-checked checkbox changes
     * isSelected() to false. Symmetric counterpart to the toggle-on test —
     * both directions must be verified because JavaScript event handlers can
     * accidentally intercept one direction while leaving the other broken.
     */
    @Test
    public void clickingCheckedCheckboxUnchecksIt() {
        CheckboxesPage checkboxesPage = new CheckboxesPage(driver());
        checkboxesPage.open();
        checkboxesPage.toggleCheckbox2();

        Assert.assertFalse(
            checkboxesPage.isCheckbox2Checked(),
            "Checkbox 2 should be unchecked after clicking it"
        );
    }
}
