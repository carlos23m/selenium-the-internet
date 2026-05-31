/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * KeyPressesTest.java
 * -------------------
 * Test class for the Key Presses feature at /key_presses.
 *
 * COVERED SCENARIOS:
 *   1. Pressing a printable character key shows "You entered: <KEY>" in the result
 *   2. Pressing the ENTER special key shows the result with "RETURN"
 *   3. Pressing the TAB special key shows the result with "TAB"
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.KeyPressesPage;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;

public class KeyPressesTest extends BaseTest {

    /**
     * PRINTABLE KEY: Presses "A" (uppercase) and verifies the result element
     * contains "A". The page reports the keyup event's key name — printable characters
     * appear as their uppercase value regardless of shift state.
     */
    @Test
    public void pressingACharacterKeyDisplaysItInResult() {
        KeyPressesPage page = new KeyPressesPage(driver());
        page.open();
        page.pressCharacterKey("A");

        Assert.assertTrue(
            page.getResultText().contains("A"),
            "Result should show the key that was pressed"
        );
    }

    /**
     * SPECIAL KEY — ESCAPE: Presses Keys.ESCAPE and checks the result reads "ESCAPE".
     * ESCAPE is used rather than RETURN because pressing Enter in a text input can
     * trigger form submission and navigate away from the page, preventing the result
     * element from becoming visible.
     */
    @Test
    public void pressingEscapeDisplaysEscapeInResult() {
        KeyPressesPage page = new KeyPressesPage(driver());
        page.open();
        page.pressSpecialKey(Keys.ESCAPE);

        Assert.assertTrue(
            page.getResultText().contains("ESCAPE"),
            "Result should show 'ESCAPE' when the Escape key is pressed"
        );
    }

    /**
     * SPECIAL KEY — TAB: Presses Keys.TAB and checks the result reads "TAB".
     * Tab normally moves browser focus, but the page's keyup handler on the body
     * captures it before the default focus-shift completes, so it still registers.
     */
    @Test
    public void pressingTabDisplaysTabInResult() {
        KeyPressesPage page = new KeyPressesPage(driver());
        page.open();
        page.pressSpecialKey(Keys.TAB);

        Assert.assertTrue(
            page.getResultText().contains("TAB"),
            "Result should show 'TAB' when the Tab key is pressed"
        );
    }
}
