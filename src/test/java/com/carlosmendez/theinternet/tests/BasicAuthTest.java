/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * BasicAuthTest.java
 * ------------------
 * Test class for the Basic Auth feature at /basic_auth.
 *
 * COVERED SCENARIOS:
 *   1. Navigating with valid credentials via HasAuthentication shows the success message
 *
 * CREDENTIALS (The Internet):
 *   Username: admin  Password: admin
 *   Publicly documented on the site — no secrets management needed.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.BasicAuthPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BasicAuthTest extends BaseTest {

    /**
     * AUTHENTICATED ACCESS: Registers admin/admin credentials via Selenium 4's
     * HasAuthentication before navigating, which pre-empts the browser's 401 dialog.
     * The assertion on "Congratulations" confirms the server accepted the credentials
     * and rendered the protected page — not just that the navigation completed.
     */
    @Test
    public void accessWithValidCredentialsShowsSuccessMessage() {
        BasicAuthPage page = new BasicAuthPage(driver());
        page.openWithCredentials("admin", "admin");

        Assert.assertTrue(page.isAuthenticationSuccessful(),
            "Page should show a 'Congratulations' message after successful Basic Auth");
    }
}
