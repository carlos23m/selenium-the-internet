/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * DropdownTest.java
 * -----------------
 * Test class for the Dropdown feature at /dropdown.
 *
 * COVERED SCENARIOS:
 *   1. Default state — the placeholder "Please select an option" is selected on load
 *   2. Select by visible text — choosing "Option 1" and verifying selection
 *   3. Select by value  — choosing via the value attribute ("2") and verifying "Option 2"
 *
 * WHY TWO SELECTION METHODS:
 *   Real applications expose <option> elements with both a value attribute and visible
 *   display text. Verifying both selectByVisibleText and selectByValue ensures the
 *   Select wrapper works correctly for either approach a future automation engineer
 *   might choose, and exercises the full API surface.
 *
 * DESIGN PRINCIPLES:
 *   Each test opens the page fresh (no shared state) and asserts a single outcome,
 *   keeping failures diagnostic and tests order-independent.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.DropdownPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DropdownTest extends BaseTest {

    /**
     * DEFAULT STATE: Verifies the dropdown renders with the placeholder selected before
     * any user interaction. A regression here would mean the app accidentally pre-selects
     * a value on page load, which can silently corrupt form submissions.
     */
    @Test
    public void dropdownDefaultSelectionIsPlaceholder() {
        DropdownPage dropdownPage = new DropdownPage(driver());
        dropdownPage.open();

        Assert.assertEquals(
            dropdownPage.getSelectedOptionText(),
            "Please select an option",
            "Default selected option should be the placeholder text"
        );
    }

    /**
     * SELECT BY TEXT: Verifies that Selenium's Select.selectByVisibleText() correctly
     * changes the selected option. This is the most human-readable selection method
     * and the one automation engineers reach for first.
     */
    @Test
    public void selectingOptionOneByTextWorks() {
        DropdownPage dropdownPage = new DropdownPage(driver());
        dropdownPage.open();
        dropdownPage.selectByVisibleText("Option 1");

        Assert.assertEquals(
            dropdownPage.getSelectedOptionText(),
            "Option 1",
            "Selected option should be 'Option 1' after selecting by visible text"
        );
    }

    /**
     * SELECT BY VALUE: Verifies that Select.selectByValue() correctly changes the
     * selection using the underlying HTML value attribute rather than display text.
     * This approach is more resilient to label changes and is preferred when the
     * value attribute is a stable identifier (e.g., a database key).
     */
    @Test
    public void selectingOptionTwoByValueWorks() {
        DropdownPage dropdownPage = new DropdownPage(driver());
        dropdownPage.open();
        dropdownPage.selectByValue("2");

        Assert.assertEquals(
            dropdownPage.getSelectedOptionText(),
            "Option 2",
            "Selected option should be 'Option 2' after selecting by value '2'"
        );
    }
}
