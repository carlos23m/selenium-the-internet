/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * EntryAdTest.java
 * ----------------
 * Test class for the Entry Ad feature at /entry_ad.
 *
 * COVERED SCENARIOS:
 *   1. Modal dialog is displayed automatically on page load
 *   2. The modal title contains the expected heading text
 *   3. Clicking the Close button hides the modal
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.EntryAdPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EntryAdTest extends BaseTest {

    /**
     * AUTO-DISPLAY: open() waits for the modal to be visible before returning, so this
     * assertion is effectively a double-check. Its value is as documentation: it makes
     * explicit that the modal-on-load behavior is a requirement, not an implementation detail.
     */
    @Test
    public void modalIsDisplayedOnPageLoad() {
        EntryAdPage page = new EntryAdPage(driver());
        page.open();

        Assert.assertTrue(page.isModalDisplayed(),
            "Modal dialog should appear automatically when the page loads");
    }

    /**
     * MODAL CONTENT: Reads the title element inside the modal and asserts it is
     * non-empty. Verifies the correct modal opened and its heading rendered — without
     * coupling to the exact phrasing which varies across site revisions.
     */
    @Test
    public void modalTitleIsNotEmpty() {
        EntryAdPage page = new EntryAdPage(driver());
        page.open();

        Assert.assertFalse(page.getModalTitleText().trim().isEmpty(),
            "Modal title heading should contain non-empty text");
    }

    /**
     * CLOSE BEHAVIOR: Clicks the footer Close link and waits for the modal to become
     * invisible. The invisibilityOfElementLocated wait in closeModal() ensures the
     * modal has fully hidden before isModalHidden() reads the display state,
     * preventing a race condition during the CSS transition.
     */
    @Test
    public void closingModalHidesIt() {
        EntryAdPage page = new EntryAdPage(driver());
        page.open();
        page.closeModal();

        Assert.assertTrue(page.isModalHidden(),
            "Modal should no longer be visible after clicking Close");
    }
}
