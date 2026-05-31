/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * ContextMenuPage.java
 * --------------------
 * Page Object for the Context Menu page at /context_menu.
 *
 * PURPOSE:
 *   Encapsulates the right-click interaction and resulting alert dismissal so that
 *   tests can verify context-menu behavior without raw Actions or alert API calls.
 *
 * ACTIONS API:
 *   contextClick() on an element simulates a right mouse button click, which triggers
 *   the page's custom context menu handler and a native browser alert.
 *
 * ALERT HANDLING:
 *   The right-click spawns a native JS alert — not a DOM element — so it is handled
 *   via driver.switchTo().alert(), the same pattern used in AlertsPage.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContextMenuPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions actions;

    private final By hotSpot = By.id("hot-spot");

    public ContextMenuPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/context_menu");
        wait.until(ExpectedConditions.visibilityOfElementLocated(hotSpot));
    }

    public void rightClickHotSpot() {
        actions.contextClick(driver.findElement(hotSpot)).perform();
        wait.until(ExpectedConditions.alertIsPresent());
    }

    public String getAlertText() {
        return driver.switchTo().alert().getText();
    }

    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }
}
