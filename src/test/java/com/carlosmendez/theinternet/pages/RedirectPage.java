/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * RedirectPage.java
 * -----------------
 * Page Object for the Redirect page at /redirector.
 *
 * PURPOSE:
 *   Encapsulates the redirect link interaction so tests can verify URL navigation
 *   without duplicating link-finding logic.
 *
 * REDIRECT BEHAVIOR:
 *   Clicking the "here" link sends the browser through a server-side redirect to
 *   /status_codes. Selenium's WebDriver follows redirects transparently — after
 *   the click, driver.getCurrentUrl() reflects the final destination URL, not any
 *   intermediate redirect step. Tests verify the final URL to confirm the redirect
 *   chain resolved correctly.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RedirectPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By redirectLink = By.linkText("here");

    public RedirectPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/redirector");
        wait.until(ExpectedConditions.visibilityOfElementLocated(redirectLink));
    }

    public void clickRedirectLink() {
        driver.findElement(redirectLink).click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
