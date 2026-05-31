/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * DropdownPage.java
 * -----------------
 * Page Object for the Dropdown page at /dropdown.
 *
 * PURPOSE:
 *   Encapsulates all locators and interactions for the native HTML <select> element
 *   so that test classes can work with meaningful method names rather than raw Selenium API.
 *
 * SELECT CLASS:
 *   Selenium provides a dedicated Select wrapper for <select> elements that handles
 *   option selection by visible text, by value attribute, or by index. It is always
 *   preferred over clicking raw <option> elements, which is fragile and unreliable.
 *
 * LOCATOR STRATEGY:
 *   The select element exposes a stable id="dropdown" — By.id is used for maximum
 *   speed and resilience to surrounding DOM changes.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DropdownPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By dropdownSelect = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/dropdown");
        wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownSelect));
    }

    public void selectByVisibleText(String text) {
        new Select(driver.findElement(dropdownSelect)).selectByVisibleText(text);
    }

    public void selectByValue(String value) {
        new Select(driver.findElement(dropdownSelect)).selectByValue(value);
    }

    public String getSelectedOptionText() {
        return new Select(driver.findElement(dropdownSelect)).getFirstSelectedOption().getText();
    }
}
