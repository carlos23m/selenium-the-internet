/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * CheckboxesPage.java
 * -------------------
 * Page Object for the Checkboxes page at /checkboxes.
 *
 * PURPOSE:
 *   Encapsulates locators and interactions for two checkbox inputs so that test
 *   classes can assert and toggle checkbox state without any raw Selenium calls.
 *
 * PAGE LAYOUT:
 *   The page renders a <form id="checkboxes"> containing two <input type="checkbox">
 *   elements with no individual ids. They are targeted by their position within
 *   the form using nth-of-type CSS selectors — the most readable stable option
 *   when id attributes are absent.
 *
 *   Initial state:  checkbox 1 = unchecked, checkbox 2 = checked.
 *
 * CHECKED STATE:
 *   isSelected() is the correct Selenium method for reading checkbox/radio state.
 *   Avoid reading the "checked" attribute directly — it reflects the HTML default,
 *   not the current interactive state after a user toggle.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckboxesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By checkbox1 = By.cssSelector("#checkboxes input:nth-of-type(1)");
    private final By checkbox2 = By.cssSelector("#checkboxes input:nth-of-type(2)");

    public CheckboxesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/checkboxes");
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkbox1));
    }

    public boolean isCheckbox1Checked() {
        return driver.findElement(checkbox1).isSelected();
    }

    public boolean isCheckbox2Checked() {
        return driver.findElement(checkbox2).isSelected();
    }

    public void toggleCheckbox1() {
        driver.findElement(checkbox1).click();
    }

    public void toggleCheckbox2() {
        driver.findElement(checkbox2).click();
    }
}
