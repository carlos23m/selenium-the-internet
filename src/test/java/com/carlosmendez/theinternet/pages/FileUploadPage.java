/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * FileUploadPage.java
 * -------------------
 * Page Object for the File Upload page at /upload.
 *
 * PURPOSE:
 *   Encapsulates the file upload interaction and result verification so tests can
 *   pass a file path and assert success without touching raw Selenium file input APIs.
 *
 * FILE INPUT APPROACH:
 *   The standard Selenium technique for file uploads is sendKeys() on the hidden file
 *   input element with the absolute path to the file. This works even when the input
 *   is visually styled or overlaid — Selenium interacts directly with the DOM element
 *   rather than simulating a click on a custom button. The browser then handles the
 *   file dialog natively without user interaction.
 *
 *   Important: the driver must be running locally (not remote/Grid) for sendKeys-based
 *   file upload to work without additional configuration. For remote execution,
 *   driver.setFileDetector(new LocalFileDetector()) is required.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FileUploadPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By fileInput      = By.id("file-upload");
    private final By submitButton   = By.id("file-submit");
    private final By successHeader  = By.cssSelector("h3");
    private final By uploadedFiles  = By.id("uploaded-files");

    public FileUploadPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/upload");
        wait.until(ExpectedConditions.visibilityOfElementLocated(fileInput));
    }

    public void uploadFile(String absoluteFilePath) {
        driver.findElement(fileInput).sendKeys(absoluteFilePath);
        driver.findElement(submitButton).click();
    }

    public boolean isUploadSuccessful() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(successHeader));
        return driver.findElement(successHeader).getText().contains("File Uploaded!");
    }

    public String getUploadedFileName() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(uploadedFiles));
        return driver.findElement(uploadedFiles).getText();
    }
}
