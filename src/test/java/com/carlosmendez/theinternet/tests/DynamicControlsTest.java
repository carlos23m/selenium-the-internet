/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * DynamicControlsTest.java
 * ------------------------
 * Test class for the Dynamic Controls feature at /dynamic_controls.
 *
 * COVERED SCENARIOS:
 *   Checkbox section:
 *     1. Checkbox is present on page load
 *     2. After "Remove": checkbox disappears from DOM, message reads "It's gone!"
 *     3. After "Add":    checkbox reappears in DOM, message reads "It's back!"
 *
 *   Input section:
 *     4. Text input is disabled on page load
 *     5. After "Enable": input is enabled and accepts typed text
 *
 * KEY WAIT PATTERNS:
 *   invisibilityOfElementLocated — waits for element to leave the DOM or be hidden.
 *   elementToBeClickable         — waits for element to be both visible and not disabled.
 *   These are the correct strategies for AJAX-driven DOM mutation, as opposed to
 *   Thread.sleep(), which masks real timing variability and slows the suite.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.DynamicControlsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicControlsTest extends BaseTest {

    /**
     * BASELINE: Confirms the checkbox exists in the DOM before any AJAX interaction.
     * Without this guard, the remove/add cycle tests could not distinguish between
     * "checkbox was successfully removed and added back" and "checkbox was never removed".
     */
    @Test
    public void checkboxIsPresentOnLoad() {
        DynamicControlsPage page = new DynamicControlsPage(driver());
        page.open();

        Assert.assertTrue(page.isCheckboxPresent(),
            "Checkbox should be visible before any interaction");
    }

    /**
     * REMOVE PATH: Clicks "Remove", waits for the DOM mutation to complete, then
     * asserts both that the checkbox is gone (structural check) and that the flash
     * message confirms the action (UI feedback check). Both are needed — the checkbox
     * could be hidden without the message updating, or vice versa.
     */
    @Test
    public void removingCheckboxMakesItDisappear() {
        DynamicControlsPage page = new DynamicControlsPage(driver());
        page.open();
        page.clickRemoveOrAddCheckbox();
        page.waitForCheckboxToDisappear();

        Assert.assertFalse(page.isCheckboxPresent(),
            "Checkbox should not be in the DOM after clicking Remove");
        Assert.assertTrue(page.getMessage().contains("It's gone!"),
            "Message should confirm the checkbox was removed");
    }

    /**
     * ROUND TRIP: Performs a full remove → add cycle to verify both directions of the
     * AJAX toggle work correctly. A bug that removes but never restores, or restores to
     * a broken state, would only be caught by testing the complete round trip.
     */
    @Test
    public void addingCheckboxAfterRemovalRestoresIt() {
        DynamicControlsPage page = new DynamicControlsPage(driver());
        page.open();
        page.clickRemoveOrAddCheckbox();
        page.waitForCheckboxToDisappear();

        page.clickRemoveOrAddCheckbox();
        page.waitForCheckboxToAppear();

        Assert.assertTrue(page.isCheckboxPresent(),
            "Checkbox should be back in the DOM after clicking Add");
        Assert.assertTrue(page.getMessage().contains("It's back!"),
            "Message should confirm the checkbox was added back");
    }

    /**
     * BASELINE: Confirms the text input starts disabled. Without this test, the enable
     * test could not prove the input was actually enabled — it might have always been
     * enabled and the "Enable" button had no effect.
     */
    @Test
    public void textInputIsDisabledOnLoad() {
        DynamicControlsPage page = new DynamicControlsPage(driver());
        page.open();

        Assert.assertFalse(page.isTextInputEnabled(),
            "Text input should be disabled before clicking Enable");
    }

    /**
     * ENABLE PATH: Clicks "Enable", waits for the input to become interactive via
     * elementToBeClickable, then types text and reads it back. The full end-to-end
     * verification — not just isEnabled() — confirms the input is genuinely usable,
     * not just technically enabled but blocking keyboard input for another reason.
     */
    @Test
    public void enablingInputAllowsTextEntry() {
        DynamicControlsPage page = new DynamicControlsPage(driver());
        page.open();
        page.clickEnableOrDisableInput();
        page.waitForInputToBeEnabled();

        Assert.assertTrue(page.isTextInputEnabled(),
            "Text input should be enabled after clicking Enable");

        page.typeInInput("Hello Selenium");

        Assert.assertEquals(page.getInputValue(), "Hello Selenium",
            "Typed text should be readable from the enabled input field");
    }
}
