/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * ChallengingDomTest.java
 * -----------------------
 * Test class for the Challenging DOM feature at /challenging_dom.
 *
 * COVERED SCENARIOS:
 *   1. Edit and alert buttons are findable by class-based locators (stable)
 *   2. Clicking the edit button changes its ID (proving ID-based locators would break)
 *   3. The static data table has the expected number of rows
 *   4. A specific table cell can be read by row/column index
 *
 * LESSON DEMONSTRATED:
 *   Scenario 2 is the core educational point of this page: the ID before a click is
 *   captured, a click is performed, and the ID after the click is different. An
 *   automation engineer using By.id() would get a StaleElementReferenceException
 *   or NoSuchElementException on the next interaction. Stable class-based locators
 *   survive the ID regeneration because the application's styling semantics don't change.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.ChallengingDomPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ChallengingDomTest extends BaseTest {

    /**
     * STABLE LOCATORS: Reads the IDs of the edit and alert buttons using class-based
     * selectors. If the selectors fail to find the elements, NullPointerException
     * or NoSuchElementException would be thrown — passing this test confirms the
     * class-based locators are resilient even before any ID regeneration occurs.
     */
    @Test
    public void buttonsAreLocatableByStableClassSelectors() {
        ChallengingDomPage page = new ChallengingDomPage(driver());
        page.open();

        Assert.assertNotNull(page.getEditButtonId(),
            "Edit button should be findable by .button class selector");
        Assert.assertNotNull(page.getAlertButtonId(),
            "Alert button should be findable by .button.alert class selector");
    }

    /**
     * ID REGENERATION: Captures the button's ID, clicks it, then captures it again.
     * The assertNotEquals proves the IDs are different — exactly what would break any
     * test written against By.id(). The class-based locator in the page object finds
     * the button both before and after the click without any issue.
     */
    @Test
    public void buttonIdChangesAfterClick() {
        ChallengingDomPage page = new ChallengingDomPage(driver());
        page.open();

        String idBefore = page.getEditButtonId();
        page.clickEditButton();
        String idAfter = page.getEditButtonId();

        Assert.assertNotEquals(idAfter, idBefore,
            "Edit button ID should regenerate after click — ID-based locators would fail here");
    }

    /**
     * TABLE ROW COUNT: Verifies the tbody has exactly 10 rows. Hardcoding 10 documents
     * the expected data set size and catches insertions or deletions in the template
     * that would silently shift all subsequent row-index-based cell reads.
     */
    @Test
    public void tableHasTenDataRows() {
        ChallengingDomPage page = new ChallengingDomPage(driver());
        page.open();

        Assert.assertEquals(page.getTableRowCount(), 10,
            "The static data table should have exactly 10 rows");
    }

    /**
     * CELL READ: Reads the first cell of the first row and confirms it is non-empty.
     * A non-null, non-empty value confirms the nth-child CSS selector is correctly
     * 1-based and the table data is accessible by coordinate.
     */
    @Test
    public void tableCellTextIsReadableByIndex() {
        ChallengingDomPage page = new ChallengingDomPage(driver());
        page.open();

        String cellText = page.getCellText(1, 1);

        Assert.assertFalse(cellText.isEmpty(),
            "First cell of first row should contain non-empty text");
    }
}
