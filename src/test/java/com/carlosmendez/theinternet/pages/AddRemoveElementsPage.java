/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * AddRemoveElementsPage.java
 * --------------------------
 * Page Object for the Add/Remove Elements page at /add_remove_elements.
 *
 * PURPOSE:
 *   Encapsulates interactions for dynamically adding and removing DOM elements so
 *   tests can assert on element count changes without touching raw Selenium calls.
 *
 * DOM MUTATION TESTING:
 *   Unlike static pages, this page modifies the DOM on each button click. Testing
 *   element count before and after interaction verifies that the JavaScript handler
 *   correctly appends and removes nodes — a pattern common in dynamic single-page apps.
 *
 * LOCATOR STRATEGY:
 *   The "Add Element" button has an onclick attribute used as the CSS selector hook.
 *   The dynamically added "Delete" buttons share the same onclick attribute and are
 *   collected as a list to count or interact with any of them.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.WebElement;

public class AddRemoveElementsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By addButton    = By.cssSelector("button[onclick='addElement()']");
    private final By deleteButtons = By.cssSelector("button[onclick='deleteElement()']");

    public AddRemoveElementsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/add_remove_elements/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(addButton));
    }

    public void clickAddElement() {
        driver.findElement(addButton).click();
    }

    public int getDeleteButtonCount() {
        List<WebElement> buttons = driver.findElements(deleteButtons);
        return buttons.size();
    }

    public void clickFirstDeleteButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(deleteButtons));
        driver.findElement(deleteButtons).click();
    }
}
