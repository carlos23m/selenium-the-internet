/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * RedirectTest.java
 * -----------------
 * Test class for the Redirect feature at /redirector.
 *
 * COVERED SCENARIOS:
 *   1. Clicking the redirect link navigates away from the /redirector page
 *   2. The final URL after following the redirect ends at /status_codes
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.RedirectPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RedirectTest extends BaseTest {

    /**
     * NAVIGATION AWAY: Asserts the URL no longer contains "/redirector" after clicking.
     * A weaker version of the destination check below — useful as an independent signal
     * that the link caused a navigation at all, regardless of where it landed.
     */
    @Test
    public void clickingRedirectLinkLeavesCurrentPage() {
        RedirectPage page = new RedirectPage(driver());
        page.open();
        page.clickRedirectLink();

        Assert.assertFalse(page.getCurrentUrl().contains("/redirector"),
            "After clicking the redirect link, URL should no longer be /redirector");
    }

    /**
     * DESTINATION URL: Asserts the final URL contains "/status_codes". Selenium follows
     * server-side redirects transparently, so this reflects the ultimate landing page
     * regardless of how many intermediate redirects the server issued.
     */
    @Test
    public void redirectLinkNavigatesToStatusCodesPage() {
        RedirectPage page = new RedirectPage(driver());
        page.open();
        page.clickRedirectLink();

        Assert.assertTrue(page.getCurrentUrl().contains("/status_codes"),
            "The redirect link should ultimately navigate to the /status_codes page");
    }
}
