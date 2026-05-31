/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * BasicAuthPage.java
 * ------------------
 * Page Object for the Basic Auth page at /basic_auth.
 *
 * PURPOSE:
 *   Encapsulates HTTP Basic Authentication so tests can verify protected page access
 *   without duplicating credential handling logic.
 *
 * URL CREDENTIALS APPROACH:
 *   Selenium 4's HasAuthentication API uses the CDP typed layer which requires a
 *   selenium-devtools-vNN artifact matching the exact Chrome version. When no matching
 *   artifact is available, HasAuthentication silently becomes a no-op.
 *
 *   URL credentials (https://user:pass@host/path) are simpler and do not depend on
 *   CDP. Chrome's WebDriver automation mode continues to support them even though the
 *   browser's UI blocks them for regular user navigation (since Chrome 88). This makes
 *   URL credentials the most reliable approach for automated test environments.
 *
 * CREDENTIALS (The Internet):
 *   Username: admin  Password: admin
 *   Publicly documented on the site — no secrets management needed.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasicAuthPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By successMessage = By.cssSelector(".example p");

    public BasicAuthPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openWithCredentials(String username, String password) {
        // Embed credentials in the URL — supported in WebDriver automation mode
        // regardless of Chrome's UI-level restriction on URL credentials.
        String urlWithAuth = BaseTest.BASE_URL
                .replace("https://", "https://" + username + ":" + password + "@")
                + "/basic_auth";
        driver.get(urlWithAuth);
        wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
    }

    public boolean isAuthenticationSuccessful() {
        return driver.findElement(successMessage).getText().contains("Congratulations");
    }

    public String getBodyText() {
        return driver.findElement(successMessage).getText();
    }
}
