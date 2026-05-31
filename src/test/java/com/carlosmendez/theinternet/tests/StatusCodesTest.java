/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * StatusCodesTest.java
 * --------------------
 * Test class for the Status Codes feature at /status_codes.
 *
 * COVERED SCENARIOS:
 *   1. Clicking the 200 link navigates to a page that mentions "200" in its body
 *   2. Clicking the 301 link navigates to a page that mentions "301" in its body
 *   3. Clicking the 404 link navigates to a page that mentions "404" in its body
 *   4. Clicking the 500 link navigates to a page that mentions "500" in its body
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.StatusCodesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class StatusCodesTest extends BaseTest {

    /**
     * 200 OK: Navigates to the 200 sub-page and confirms the body text explicitly
     * states "200". Each test re-opens the main page to ensure it starts from the
     * link list rather than relying on a back-navigation that might fail mid-suite.
     */
    @Test
    public void statusCode200PageMentionsCode() {
        StatusCodesPage page = new StatusCodesPage(driver());
        page.open();
        page.clickStatusCode(200);

        Assert.assertTrue(page.pageBodyMentionsCode(200),
            "The 200 status code page body should mention '200'");
    }

    /**
     * 301 REDIRECT: The server issues a 301 and redirects to the same page, which
     * then renders a body mentioning "301". Selenium follows the redirect transparently,
     * so the assertion verifies the final rendered state, not the intermediate redirect.
     */
    @Test
    public void statusCode301PageMentionsCode() {
        StatusCodesPage page = new StatusCodesPage(driver());
        page.open();
        page.clickStatusCode(301);

        Assert.assertTrue(page.pageBodyMentionsCode(301),
            "The 301 status code page body should mention '301'");
    }

    /**
     * 404 NOT FOUND: Verifies navigation to a server-side 404 response page. From
     * the test's perspective, the page renders correctly — the distinction is in the
     * HTTP layer, which this UI-level assertion proxies via body text content.
     */
    @Test
    public void statusCode404PageMentionsCode() {
        StatusCodesPage page = new StatusCodesPage(driver());
        page.open();
        page.clickStatusCode(404);

        Assert.assertTrue(page.pageBodyMentionsCode(404),
            "The 404 status code page body should mention '404'");
    }

    /**
     * 500 INTERNAL SERVER ERROR: Verifies the 500 error page renders with the correct
     * code in the body. Testing error codes is important in real projects because 5xx
     * pages often have different layouts that break selectors relying on happy-path HTML.
     */
    @Test
    public void statusCode500PageMentionsCode() {
        StatusCodesPage page = new StatusCodesPage(driver());
        page.open();
        page.clickStatusCode(500);

        Assert.assertTrue(page.pageBodyMentionsCode(500),
            "The 500 status code page body should mention '500'");
    }
}
