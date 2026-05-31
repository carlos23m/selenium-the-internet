/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * AlertsTest.java
 * ---------------
 * Test class for JavaScript alert dialog handling at /javascript_alerts.
 *
 * COVERED SCENARIOS:
 *   1. JS Alert (simple notification) — accepted, result text verified
 *   2. JS Confirm (OK/Cancel dialog) — dismissed with Cancel, result verified
 *   3. JS Prompt (text input dialog) — text entered and confirmed, value verified
 *
 * WHY THIS FEATURE IS WORTH TESTING:
 *   JavaScript alerts are a common stumbling block for automation engineers.
 *   They are NOT part of the HTML DOM — they are native browser dialogs that
 *   block page interaction until dismissed. Frameworks that rely solely on
 *   DOM queries (like some JS-based test tools) cannot handle them at all.
 *   Demonstrating alert handling in Selenium shows practical experience with
 *   real-world edge cases that go beyond standard element interactions.
 *
 * ASSERTION STYLE — assertEquals vs assertTrue:
 *   These tests use assertEquals() rather than assertTrue(contains(...)) because
 *   the result text is deterministic and exact. assertEquals() gives a better
 *   failure message: it shows both expected and actual values side by side,
 *   making root cause analysis faster when a test fails.
 *
 * EXTENDS BaseTest:
 *   Each @Test method gets a fresh browser and a fresh AlertsPage instance.
 *   No state leaks between scenarios — if one alert test fails, others are
 *   unaffected.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.AlertsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsTest extends BaseTest {

    /**
     * Verifies that accepting a simple JS alert (click OK) records the
     * correct result text on the page.
     *
     * A JS alert() is purely informational — it has no Cancel button and
     * no input field. The only action available is to accept (dismiss) it.
     * After acceptance, the page writes "You successfully clicked an alert"
     * into the #result element.
     */
    @Test
    public void acceptingJsAlertShowsSuccessMessage() {
        AlertsPage alertsPage = new AlertsPage(driver());
        alertsPage.open();
        alertsPage.triggerJsAlertAndAccept();

        // assertEquals is preferred here over assertTrue(contains(...))
        // because the full string is known and exact matching gives clearer failures
        Assert.assertEquals(
            alertsPage.getResultText(),
            "You successfully clicked an alert",
            "Result text should confirm alert was accepted"
        );
    }

    /**
     * Verifies that dismissing a JS confirm dialog (click Cancel) records
     * "You clicked: Cancel" in the result — not the OK result.
     *
     * This test validates the dismiss() path specifically. A QA who only tests
     * the OK path misses the Cancel branch — a real code path in the application.
     * Both branches of a confirm dialog should be covered.
     */
    @Test
    public void dismissingJsConfirmShowsCancelMessage() {
        AlertsPage alertsPage = new AlertsPage(driver());
        alertsPage.open();
        alertsPage.triggerJsConfirmAndDismiss();

        Assert.assertEquals(
            alertsPage.getResultText(),
            "You clicked: Cancel",
            "Dismissing the confirm dialog should record 'Cancel' as the result"
        );
    }

    /**
     * Verifies that text entered into a JS prompt dialog is captured and
     * reflected back in the result text.
     *
     * This tests the most complex alert type: the prompt includes a native
     * text input field that Selenium populates via alert.sendKeys() — a
     * method on the Alert interface, not on a WebElement.
     * The application reads the input value and writes it into #result:
     * "You entered: <text>"
     */
    @Test
    public void enteringTextInJsPromptIsCaptured() {
        AlertsPage alertsPage = new AlertsPage(driver());
        alertsPage.open();
        alertsPage.triggerJsPromptAndEnterText("Hello from Selenium");

        Assert.assertEquals(
            alertsPage.getResultText(),
            "You entered: Hello from Selenium",
            "The text typed into the prompt should appear verbatim in the result"
        );
    }
}
