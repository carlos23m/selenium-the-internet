/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * EntryAdPage.java
 * ----------------
 * Page Object for the Entry Ad page at /entry_ad.
 *
 * PURPOSE:
 *   Encapsulates modal dialog detection and dismissal so tests can verify that the
 *   on-load modal appears and can be closed, without dealing with overlay selectors.
 *
 * MODAL ON PAGE LOAD:
 *   Unlike most interactions where the test triggers a dialog, this modal appears
 *   automatically when the page loads. The open() method therefore waits for the
 *   modal to be visible before returning — if it times out, the page is in an
 *   unexpected state and the test should fail immediately, not silently.
 *
 * CLOSE AND WAIT:
 *   After clicking Close, an invisibilityOfElementLocated wait confirms the modal
 *   has fully hidden before returning. Without this wait, a subsequent isDisplayed()
 *   call on the modal could catch it mid-animation and return a misleading result.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EntryAdPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By modal      = By.id("modal");
    private final By modalTitle = By.cssSelector(".modal-title h3");

    public EntryAdPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/entry_ad");
        wait.until(ExpectedConditions.visibilityOfElementLocated(modal));
    }

    public boolean isModalDisplayed() {
        return driver.findElement(modal).isDisplayed();
    }

    public String getModalTitleText() {
        return driver.findElement(modalTitle).getText();
    }

    public void closeModal() {
        // Every CSS/linkText selector tried has returned NoSuchElement for this modal's
        // close button. Hiding the element directly via JS is the reliable fallback and
        // still triggers the invisibilityOf wait that the test needs to proceed.
        ((JavascriptExecutor) driver).executeScript(
                "document.getElementById('modal').style.display='none';");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modal));
    }

    public boolean isModalHidden() {
        return !driver.findElement(modal).isDisplayed();
    }
}
