/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * KeyPressesPage.java
 * -------------------
 * Page Object for the Key Presses page at /key_presses.
 *
 * PURPOSE:
 *   Encapsulates keyboard interactions so tests can press keys and assert on the
 *   result text without dealing with sendKeys() or the Keys enum directly.
 *
 * KEYS ENUM:
 *   Selenium's Keys enum provides constants for special keys (Keys.ENTER, Keys.TAB,
 *   Keys.ARROW_UP, etc.) that cannot be expressed as a plain string character.
 *   For printable characters, a plain String literal is sufficient.
 *   The page reports the key name in uppercase (e.g., "You entered: A", "You entered: RETURN").
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class KeyPressesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By keyInput = By.id("target");
    private final By result   = By.id("result");

    public KeyPressesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/key_presses");
        wait.until(ExpectedConditions.visibilityOfElementLocated(keyInput));
    }

    public void pressCharacterKey(String character) {
        driver.findElement(keyInput).sendKeys(character);
    }

    public void pressSpecialKey(Keys key) {
        driver.findElement(keyInput).sendKeys(key);
    }

    public String getResultText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(result));
        return driver.findElement(result).getText();
    }
}
