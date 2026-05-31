/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * LoginPage.java
 * --------------
 * Page Object for the Form Authentication page at /login.
 *
 * PURPOSE:
 *   Encapsulates all locators and interactions for the login screen so that
 *   test classes contain zero raw Selenium API calls. If the page's HTML changes
 *   (e.g., the button selector or flash message ID), this is the only file that
 *   needs updating — not every test that exercises login.
 *
 * PAGE OBJECT MODEL (POM):
 *   The core pattern of this framework. Each page of the application gets its
 *   own class that exposes meaningful business-level methods (login(), open(),
 *   getFlashMessage()) rather than low-level Selenium calls. Tests become
 *   readable, maintainable, and decoupled from the DOM structure.
 *
 * LOCATOR STRATEGY — By.id vs By.cssSelector:
 *   The Internet exposes standard HTML ids on its form fields (id="username",
 *   id="password"). By.id is the fastest and most stable locator type: IDs are
 *   unique by spec, Selenium uses a direct getElementById lookup, and they are
 *   unaffected by CSS restructuring. The submit button lacks a stable id, so a
 *   CSS attribute selector (button[type='submit']) is used — still specific and
 *   resilient to text changes.
 *
 * EXPLICIT WAITS:
 *   Every interaction that could be affected by page load time or DOM rendering
 *   is guarded by WebDriverWait + ExpectedConditions. This makes the test
 *   self-pacing rather than relying on arbitrary Thread.sleep() calls.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // --- Locators ---
    // Declared as class fields so they are defined once and reused across methods.
    // Using 'final' communicates that these locators never change after construction.
    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    // CSS attribute selector: targets the submit button regardless of its text label
    private final By loginButton   = By.cssSelector("button[type='submit']");
    // #flash is used for BOTH success and error messages on this page
    private final By flashMessage  = By.id("flash");

    /**
     * Constructor receives the already-configured WebDriver from BaseTest.
     * The Page Object does not create or manage the driver — that is BaseTest's
     * responsibility. This keeps driver lifecycle in one place.
     *
     * @param driver Active WebDriver session from BaseTest
     */
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        // 10-second ceiling for any explicit wait on this page
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Navigates to the login page and waits until the username field is
     * visible — confirming the page has fully loaded before any test interaction.
     */
    public void open() {
        driver.get(BaseTest.BASE_URL + "/login");
        // Explicit readiness check: don't proceed until the form is actually rendered
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
    }

    /**
     * Fills in credentials and submits the form.
     * Works for both valid and invalid credential scenarios — the caller
     * (the test) decides what data to pass and what outcome to assert.
     *
     * @param username Value typed into the username field
     * @param password Value typed into the password field
     */
    public void login(String username, String password) {
        driver.findElement(usernameInput).sendKeys(username);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    /**
     * Returns the text content of the flash message element.
     * Waits for the message to become visible first, since it is injected
     * into the DOM asynchronously after form submission.
     * Used to verify both success ("You logged into a secure area!") and
     * error ("Your username is invalid!", "Your password is invalid!") states.
     *
     * @return Full text string of the #flash element
     */
    public String getFlashMessage() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(flashMessage)
        ).getText();
    }

    /**
     * Checks whether the browser was redirected to the /secure path.
     * A successful login always navigates to /secure; failed logins stay on /login.
     * Used as the primary assertion for valid-login tests.
     *
     * @return true if the current URL contains "/secure"
     */
    public boolean isOnSecurePage() {
        return driver.getCurrentUrl().contains("/secure");
    }
}
