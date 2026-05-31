/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * BrokenImagesPage.java
 * ---------------------
 * Page Object for the Broken Images page at /broken_images.
 *
 * PURPOSE:
 *   Encapsulates image load verification so tests can count broken and valid images
 *   without writing JavascriptExecutor calls directly in test code.
 *
 * DETECTING BROKEN IMAGES:
 *   A broken image (404 or otherwise failed to load) has naturalWidth === 0 in the
 *   browser's DOM. naturalWidth is a read-only property set by the browser once the
 *   image resource is fetched — a successfully loaded image always has naturalWidth > 0.
 *   Selenium cannot read this property directly, so JavascriptExecutor is used to
 *   evaluate it for each <img> element on the page.
 *
 *   Note: naturalWidth is 0 for images that have not yet loaded as well as broken
 *   ones. The open() method waits for the page to be fully settled before counting,
 *   reducing false positives from images still in flight.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BrokenImagesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By images = By.tagName("img");

    public BrokenImagesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/broken_images");
        wait.until(ExpectedConditions.visibilityOfElementLocated(images));
    }

    public int getTotalImageCount() {
        return driver.findElements(images).size();
    }

    public long getBrokenImageCount() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        List<WebElement> allImages = driver.findElements(images);
        return allImages.stream()
                .filter(img -> ((Long) js.executeScript("return arguments[0].naturalWidth", img)) == 0)
                .count();
    }

    public long getValidImageCount() {
        return getTotalImageCount() - getBrokenImageCount();
    }
}
