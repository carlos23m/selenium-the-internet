/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * HorizontalSliderPage.java
 * -------------------------
 * Page Object for the Horizontal Slider page at /horizontal_slider.
 *
 * PURPOSE:
 *   Encapsulates range input manipulation so tests can set slider values and read
 *   the displayed result without direct Selenium key-press sequences.
 *
 * RANGE INPUT INTERACTION:
 *   <input type="range"> does not accept sendKeys() with a numeric string to jump
 *   directly to a value. The correct approach is to focus the element and send
 *   arrow key presses — each press moves the slider by one step (0.5 on this page).
 *   The displayed value in <span id="range"> is kept in sync by the page's JavaScript.
 *
 * STEP SIZE:
 *   The page's jQuery UI slider uses a step of 0.5, min=0, max=5. One ARROW_RIGHT
 *   press moves the value by 0.5. To reach value 2.0, send 4 right-arrow presses
 *   from the default position of 0.
 *
 * KEY TARGET — .ui-slider-handle, NOT input[type='range']:
 *   The visible jQuery UI slider creates a .ui-slider-handle div that intercepts
 *   keyboard events and applies step=0.5. The underlying <input type='range'> is
 *   hidden and uses the browser's native step=1. Sending arrow keys to the wrong
 *   element causes the displayed value to change by 1 instead of 0.5.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HorizontalSliderPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // The page uses a native <input type="range"> — no jQuery UI overlay.
    private final By sliderHandle = By.cssSelector("input[type='range']");
    private final By valueDisplay = By.id("range");

    public HorizontalSliderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/horizontal_slider");
        wait.until(ExpectedConditions.visibilityOfElementLocated(sliderHandle));
    }

    public void moveRight(int steps) {
        for (int i = 0; i < steps; i++) {
            driver.findElement(sliderHandle).sendKeys(Keys.ARROW_RIGHT);
        }
    }

    public void moveLeft(int steps) {
        for (int i = 0; i < steps; i++) {
            driver.findElement(sliderHandle).sendKeys(Keys.ARROW_LEFT);
        }
    }

    public String getDisplayedValue() {
        return driver.findElement(valueDisplay).getText();
    }
}
