/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * WindowsPage.java
 * ----------------
 * Page Object for the Multiple Windows page at /windows.
 *
 * PURPOSE:
 *   Encapsulates the multi-window workflow: clicking a link that opens a new browser
 *   window, switching the driver's focus to that window, reading its content, and
 *   switching back — so test classes express intent without managing window handles.
 *
 * WINDOW HANDLES:
 *   Selenium identifies open browser windows by opaque string handles. When a new
 *   window opens, getWindowHandles() returns the full set; the new window's handle
 *   is the one not present in the original set. After finding it, switchTo().window()
 *   redirects all subsequent driver calls to that window. Switching back requires
 *   the original handle, which is captured before the click.
 *
 * WAIT STRATEGY:
 *   numberOfWindowsToBe(2) polls until the second window has actually opened before
 *   attempting to read its handle. Without this wait, a race condition causes
 *   getWindowHandles() to return only one handle and the switch fails.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class WindowsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By newWindowLink = By.linkText("Click Here");
    private final By newWindowHeading = By.tagName("h3");

    private String mainWindowHandle;

    public WindowsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/windows");
        wait.until(ExpectedConditions.visibilityOfElementLocated(newWindowLink));
        mainWindowHandle = driver.getWindowHandle();
    }

    public void clickOpenNewWindowLink() {
        driver.findElement(newWindowLink).click();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
    }

    public void switchToNewWindow() {
        Set<String> allHandles = driver.getWindowHandles();
        for (String handle : allHandles) {
            if (!handle.equals(mainWindowHandle)) {
                driver.switchTo().window(handle);
                return;
            }
        }
    }

    public String getNewWindowHeadingText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(newWindowHeading));
        return driver.findElement(newWindowHeading).getText();
    }

    public void switchBackToMainWindow() {
        driver.switchTo().window(mainWindowHandle);
    }
}
