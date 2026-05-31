/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * GeolocationPage.java
 * --------------------
 * Page Object for the Geolocation page at /geolocation.
 *
 * PURPOSE:
 *   Encapsulates CDP-based geolocation mocking and coordinate reading so tests can
 *   verify browser geolocation behavior without real GPS hardware or user prompts.
 *
 * CDP GEOLOCATION MOCK:
 *   navigator.geolocation.getCurrentPosition() calls the browser's platform API,
 *   which normally prompts the user for permission and reads from the OS location
 *   service. In automated headless tests neither is available.
 *
 *   Two CDP commands solve this:
 *   1. Emulation.setGeolocationOverride — injects fake latitude/longitude/accuracy
 *      values that the browser's geolocation API returns instead of real GPS data.
 *   2. Browser.grantPermissions — pre-grants the "geolocation" permission for the
 *      page's origin, bypassing the permission prompt entirely.
 *
 *   These must both be called BEFORE clicking "Where am I?" so the geolocation API
 *   returns our mocked values instead of throwing a PermissionDeniedError.
 *
 * CHROME DRIVER CAST:
 *   CDP commands are available on ChromeDriver specifically. The cast is safe here
 *   because BaseTest always creates a ChromeDriver instance.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class GeolocationPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By whereAmIButton = By.cssSelector(".example button");
    private final By latitude       = By.id("lat-value");
    private final By longitude      = By.id("long-value");

    public GeolocationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/geolocation");
        wait.until(ExpectedConditions.visibilityOfElementLocated(whereAmIButton));
    }

    public void mockCoordinates(double lat, double lng) {
        ChromeDriver chrome = (ChromeDriver) driver;
        chrome.executeCdpCommand("Emulation.setGeolocationOverride",
                Map.of("latitude", lat, "longitude", lng, "accuracy", 1.0));
        chrome.executeCdpCommand("Browser.grantPermissions",
                Map.of("origin", BaseTest.BASE_URL, "permissions", List.of("geolocation")));
    }

    public void clickWhereAmI() {
        driver.findElement(whereAmIButton).click();
    }

    public String getLatitudeText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(latitude));
        return driver.findElement(latitude).getText();
    }

    public String getLongitudeText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(longitude));
        return driver.findElement(longitude).getText();
    }
}
