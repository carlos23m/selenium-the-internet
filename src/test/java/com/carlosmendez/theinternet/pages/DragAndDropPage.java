/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * DragAndDropPage.java
 * --------------------
 * Page Object for the Drag and Drop page at /drag_and_drop.
 *
 * PURPOSE:
 *   Encapsulates the drag-and-drop interaction and post-drag state reading so tests
 *   can verify column header swaps without dealing with event simulation directly.
 *
 * HTML5 DRAG EVENTS vs SELENIUM ACTIONS:
 *   This page uses the HTML5 Drag and Drop API (dragstart, dragenter, dragover, drop,
 *   dragend events). Selenium's Actions.dragAndDrop() synthesizes mouse events, which
 *   do NOT fire the HTML5 drag event sequence — the browser intercepts mouse events
 *   differently from the dedicated drag lifecycle. The result is that Actions fails
 *   silently: no error thrown, but no swap occurs.
 *
 *   The fix is to dispatch the HTML5 drag events explicitly via JavascriptExecutor,
 *   which bypasses the mouse-event layer and hits the application's event listeners
 *   directly. This is a well-known workaround for HTML5 D&D pages in Selenium.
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

public class DragAndDropPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By columnA       = By.id("column-a");
    private final By columnB       = By.id("column-b");
    private final By columnAHeader = By.cssSelector("#column-a header");
    private final By columnBHeader = By.cssSelector("#column-b header");

    public DragAndDropPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/drag_and_drop");
        wait.until(ExpectedConditions.visibilityOfElementLocated(columnA));
    }

    public String getColumnAHeaderText() {
        return driver.findElement(columnAHeader).getText();
    }

    public String getColumnBHeaderText() {
        return driver.findElement(columnBHeader).getText();
    }

    // Dispatches the full HTML5 drag event sequence via JavaScript because
    // Selenium's mouse-based Actions API does not trigger dragstart/drop handlers.
    // dataTransfer is intentionally omitted — passing a plain JS object to DragEventInit
    // is invalid and Chrome may reject it; the page's swap logic does not need data transfer.
    // Uses new DataTransfer() so the page's drop handler receives a real DataTransfer
    // object it can interrogate. Plain DragEvent without dataTransfer caused the swap
    // handler to silently no-op because it could not read the drag source identity.
    public void dragColumnAOntoColumnB() {
        WebElement source = driver.findElement(columnA);
        WebElement target = driver.findElement(columnB);
        ((JavascriptExecutor) driver).executeScript(
            "function sim(src, dst) {" +
            "  var dt = new DataTransfer();" +
            "  var mk = function(t) { return new DragEvent(t, {bubbles:true, cancelable:true, dataTransfer:dt}); };" +
            "  src.dispatchEvent(mk('dragstart'));" +
            "  dst.dispatchEvent(mk('dragenter'));" +
            "  dst.dispatchEvent(mk('dragover'));" +
            "  dst.dispatchEvent(mk('drop'));" +
            "  src.dispatchEvent(mk('dragend'));" +
            "} sim(arguments[0], arguments[1]);",
            source, target
        );
    }
}
