/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * InputsTest.java
 * ---------------
 * Test class for the Inputs feature at /inputs.
 *
 * COVERED SCENARIOS:
 *   1. Typing a number into the input sets the field value
 *   2. Arrow-up key increments the value by 1 per press (default step)
 *   3. Arrow-down key decrements the value by 1 per press
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.InputsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InputsTest extends BaseTest {

    /**
     * DIRECT INPUT: Clears the field and types "42", then reads back getDomProperty("value").
     * getDomProperty is used instead of getDomAttribute — the attribute reflects the HTML
     * default, while the property reflects the current interactive state after typing.
     */
    @Test
    public void typingANumberSetsTheInputValue() {
        InputsPage page = new InputsPage(driver());
        page.open();
        page.typeNumber("42");

        Assert.assertEquals(page.getValue(), "42",
            "Input value should match the number that was typed");
    }

    /**
     * INCREMENT: Types 5 then presses ARROW_UP three times. The default step for
     * type="number" is 1, so the expected result is 8. Testing with a non-trivial
     * count (3) rather than 1 confirms each press increments independently.
     */
    @Test
    public void arrowUpKeyIncrementsValue() {
        InputsPage page = new InputsPage(driver());
        page.open();
        page.typeNumber("5");
        page.incrementWithArrowKey(3);

        Assert.assertEquals(page.getValue(), "8",
            "Three arrow-up presses should increment the value from 5 to 8");
    }

    /**
     * DECREMENT: Types 10 then presses ARROW_DOWN four times. Symmetric counterpart
     * to the increment test — decrement is a separate key handler path and could
     * break independently of increment.
     */
    @Test
    public void arrowDownKeyDecrementsValue() {
        InputsPage page = new InputsPage(driver());
        page.open();
        page.typeNumber("10");
        page.decrementWithArrowKey(4);

        Assert.assertEquals(page.getValue(), "6",
            "Four arrow-down presses should decrement the value from 10 to 6");
    }
}
