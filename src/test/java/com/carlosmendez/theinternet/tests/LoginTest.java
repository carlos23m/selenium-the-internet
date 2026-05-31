/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * LoginTest.java
 * --------------
 * Test class for the Form Authentication feature at /login.
 *
 * COVERED SCENARIOS:
 *   1. Happy path  — valid credentials redirect to /secure with a success message
 *   2. Invalid user — wrong username shows the "username is invalid" error
 *   3. Wrong pass  — correct username but wrong password shows "password is invalid"
 *
 * DESIGN PRINCIPLES:
 *
 *   Extends BaseTest:
 *     WebDriver is created and destroyed automatically via @BeforeMethod /
 *     @AfterMethod inherited from BaseTest. No setup boilerplate here.
 *
 *   Negative tests (scenarios 2 & 3):
 *     A test suite that only verifies the happy path is incomplete. Error states
 *     are real user flows and often have bugs of their own. assertFalse() and
 *     tests that expect failure are just as important as assertTrue() tests.
 *
 *   Assertion messages:
 *     Every Assert call includes a human-readable failure message as the last
 *     argument. When a test fails in CI, this message appears in the report
 *     immediately — no need to decode which assertion failed or why.
 *
 *   Test isolation:
 *     Each @Test method is fully independent. There is no shared state between
 *     tests — each gets a fresh browser session from BaseTest.setUp(). This
 *     means tests can run in any order or in parallel without affecting each other.
 *
 * CREDENTIALS (The Internet):
 *   Valid: username="tomsmith", password="SuperSecretPassword!"
 *   These are publicly documented on the site itself — no secrets management needed.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    /**
     * HAPPY PATH: Verifies that a user with valid credentials is redirected to
     * the secure area and sees the success flash message.
     *
     * Two assertions are used intentionally:
     *   1. URL check — confirms the redirect happened (the security gate worked)
     *   2. Message check — confirms the correct UI feedback was shown to the user
     * Either assertion alone would be less thorough; together they verify both
     * the navigation state and the visual confirmation.
     */
    @Test
    public void userCanLoginWithValidCredentials() {
        LoginPage loginPage = new LoginPage(driver());
        loginPage.open();
        loginPage.login("tomsmith", "SuperSecretPassword!");

        Assert.assertTrue(
            loginPage.isOnSecurePage(),
            "User should be redirected to /secure after valid login"
        );
        Assert.assertTrue(
            loginPage.getFlashMessage().contains("You logged into a secure area"),
            "Success flash message should be displayed"
        );
    }

    /**
     * NEGATIVE TEST: Verifies that a non-existent username is rejected.
     *
     * assertFalse on isOnSecurePage() is the critical check: confirms the user
     * was NOT granted access. The message assertion verifies that the error
     * correctly identifies the username (not the password) as the problem —
     * important UX distinction that prevents user confusion.
     */
    @Test
    public void userCannotLoginWithInvalidUsername() {
        LoginPage loginPage = new LoginPage(driver());
        loginPage.open();
        loginPage.login("wronguser", "SuperSecretPassword!");

        Assert.assertFalse(
            loginPage.isOnSecurePage(),
            "User should NOT be on /secure after invalid login"
        );
        Assert.assertTrue(
            loginPage.getFlashMessage().contains("Your username is invalid"),
            "Error flash message should mention 'username is invalid'"
        );
    }

    /**
     * NEGATIVE TEST: Verifies that a correct username with a wrong password is rejected.
     *
     * This is a separate scenario from the invalid-username test because the
     * application returns a different error message for each case. Both paths
     * must be verified independently.
     *
     * Note: assertFalse has no failure message here — the test name makes the
     * intent clear. Assertion messages are most valuable when the assertion
     * itself is ambiguous; here it is not.
     */
    @Test
    public void userCannotLoginWithWrongPassword() {
        LoginPage loginPage = new LoginPage(driver());
        loginPage.open();
        loginPage.login("tomsmith", "wrongpassword");

        Assert.assertFalse(loginPage.isOnSecurePage(), "User should NOT be on /secure after wrong password");
        Assert.assertTrue(
            loginPage.getFlashMessage().contains("Your password is invalid"),
            "Error flash message should mention 'password is invalid'"
        );
    }
}
