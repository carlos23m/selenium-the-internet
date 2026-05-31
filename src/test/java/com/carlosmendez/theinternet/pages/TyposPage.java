/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * TyposPage.java
 * --------------
 * Page Object for the Typos page at /typos.
 *
 * PURPOSE:
 *   Encapsulates paragraph text reading so tests can assert on stable substrings
 *   without coupling to exact content that may contain a random typo.
 *
 * TYPO BEHAVIOR:
 *   The page occasionally swaps two adjacent characters in its body text — the same
 *   sentence appears with a transposition error on roughly half of page loads.
 *   Testing exact equality ("Sometimes you'll see a typo, sometimes you won't.")
 *   would fail on any load where the typo variant is served.
 *
 *   The correct pattern is to assert on the part of the text that is stable across
 *   both variants (e.g., the opening word "Sometimes"), or to normalize the text
 *   and check for expected keywords. This is a representative real-world scenario:
 *   production text sometimes has encoding quirks, whitespace differences, or
 *   locale-dependent characters — tests that match on stable subsets are more
 *   durable than those asserting on exact strings.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.stream.Collectors;

public class TyposPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // All paragraphs are collected and joined so assertions find the right sentence
    // even when the page splits text across two <p> elements.
    private final By paragraph = By.cssSelector(".example p");

    public TyposPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/typos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(paragraph));
    }

    public String getParagraphText() {
        // Join all matched paragraphs so the assertion finds the typo sentence
        // even when the page splits it across two <p> elements.
        return driver.findElements(paragraph).stream()
                .map(WebElement::getText)
                .collect(Collectors.joining(" "));
    }
}
