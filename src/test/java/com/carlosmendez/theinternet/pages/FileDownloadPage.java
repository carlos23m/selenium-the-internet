/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * FileDownloadPage.java
 * ---------------------
 * Page Object for the File Download page at /download.
 *
 * PURPOSE:
 *   Encapsulates file download link interaction so tests can trigger downloads and
 *   assert on the resulting filesystem artifact without duplicating link-finding logic.
 *
 * DOWNLOAD DIRECTORY CONFIGURATION:
 *   Chrome does not auto-download in headless mode without explicit configuration.
 *   The test class configures ChromeDriver via the CDP command "Page.setDownloadBehavior"
 *   to allow downloads and specify the target directory — this must happen before
 *   calling any method on this page object. See FileDownloadTest for the setup.
 *
 * FILE VERIFICATION:
 *   Selenium cannot observe the download progress directly. After clicking the link
 *   the test polls the download directory using a time-bounded loop until a complete
 *   file (non-zero bytes) appears. Downloading a .tmp partial file that Chrome renames
 *   when complete is handled by checking file size > 0 rather than just file presence.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class FileDownloadPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By downloadLinks = By.cssSelector(".example a");

    public FileDownloadPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/download");
        wait.until(ExpectedConditions.visibilityOfElementLocated(downloadLinks));
    }

    public List<String> getAvailableFileNames() {
        return driver.findElements(downloadLinks).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public void clickFirstDownloadLink() {
        driver.findElement(downloadLinks).click();
    }

    public String getFirstDownloadLinkName() {
        return driver.findElement(downloadLinks).getText();
    }
}
