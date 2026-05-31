/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * DisappearingElementsPage.java
 * -----------------------------
 * Page Object for the Disappearing Elements page at /disappearing_elements.
 *
 * PURPOSE:
 *   Encapsulates nav item detection so tests can assert on stable items that always
 *   appear and verify that the total count stays within an expected range.
 *
 * DISAPPEARING ELEMENTS BEHAVIOR:
 *   The page's navigation occasionally renders an extra item ("Sign In" or similar)
 *   that is absent on other loads. This simulates a real-world pattern where feature
 *   flags, A/B tests, or session state can cause UI elements to appear or disappear.
 *
 *   Tests should NOT assert on the exact count of nav items — that would fail half
 *   the time. The correct approach is to:
 *   1. Assert on items that ALWAYS appear (the stable baseline).
 *   2. Assert that the total is within an acceptable range [min, max].
 *   This pattern is fundamental for writing reliable tests against dynamic UIs.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class DisappearingElementsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // The page renders a plain <ul> with no class — broad selector is intentional.
    private final By navItems = By.cssSelector(".example ul li a");

    public DisappearingElementsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/disappearing_elements");
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(navItems));
    }

    public List<String> getNavItemTexts() {
        return driver.findElements(navItems).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public int getNavItemCount() {
        return driver.findElements(navItems).size();
    }

    public boolean isNavItemPresent(String text) {
        return getNavItemTexts().stream()
                .anyMatch(t -> t.equalsIgnoreCase(text));
    }

    public void refresh() {
        driver.navigate().refresh();
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(navItems));
    }
}
