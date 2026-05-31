/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * FloatingMenuPage.java
 * ---------------------
 * Page Object for the Floating Menu page at /floating_menu.
 *
 * PURPOSE:
 *   Encapsulates page scrolling and visibility assertions on a fixed navigation bar
 *   so tests can verify that the menu remains accessible after the user scrolls down.
 *
 * CSS POSITION: FIXED:
 *   The menu uses CSS position:fixed, which anchors it to the viewport regardless of
 *   scroll position. Testing this matters because a common regression is accidentally
 *   changing the menu to position:absolute or position:relative, which would cause
 *   it to scroll out of view. isDisplayed() returns true if the element is in the
 *   viewport and has non-zero dimensions — exactly what we need here.
 *
 * SCROLLING VIA JAVASCRIPT:
 *   window.scrollBy() moves the page by a relative pixel offset. Using 1500px
 *   ensures we scroll well past the initial viewport height (typically 768-1080px)
 *   so the test exercises the fixed-position behavior under realistic conditions.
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
import java.util.stream.Collectors;

public class FloatingMenuPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By menu      = By.id("menu");
    private final By menuLinks = By.cssSelector("#menu a");

    public FloatingMenuPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/floating_menu");
        wait.until(ExpectedConditions.visibilityOfElementLocated(menu));
    }

    public boolean isMenuVisible() {
        return driver.findElement(menu).isDisplayed();
    }

    public void scrollDown(int pixels) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, " + pixels + ")");
    }

    public List<String> getMenuLinkTexts() {
        return driver.findElements(menuLinks).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public void clickMenuLink(String text) {
        driver.findElements(menuLinks).stream()
                .filter(el -> el.getText().equalsIgnoreCase(text))
                .findFirst()
                .ifPresent(WebElement::click);
    }
}
