/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * HoversPage.java
 * ---------------
 * Page Object for the Hovers page at /hovers.
 *
 * PURPOSE:
 *   Encapsulates mouse hover interactions and revealed caption assertions so tests
 *   can verify tooltip/overlay behavior without dealing with the Actions API directly.
 *
 * ACTIONS API — moveToElement():
 *   Hovering is performed by Actions.moveToElement(), which moves the virtual mouse
 *   cursor to the center of the target element. This fires the mouseover/mouseenter
 *   DOM events that trigger the CSS :hover state and any associated JavaScript handlers,
 *   causing the hidden figcaption to become visible.
 *
 * INDEX:
 *   The page has three user figures (0-based). Each hover reveals a caption with the
 *   user's name ("name: user1", "name: user2", "name: user3") and a profile link.
 *   Methods accept a 0-based index matching the DOM order.
 */

package com.carlosmendez.theinternet.pages;

import com.carlosmendez.theinternet.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HoversPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions actions;

    private final By figureImages  = By.cssSelector(".figure img");
    private final By figcaptions   = By.cssSelector(".figcaption h5");

    public HoversPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/hovers");
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(figureImages));
    }

    public void hoverOverFigure(int zeroBasedIndex) {
        List<WebElement> figures = driver.findElements(figureImages);
        actions.moveToElement(figures.get(zeroBasedIndex)).perform();
    }

    public String getFigcaptionText(int zeroBasedIndex) {
        List<WebElement> captions = driver.findElements(figcaptions);
        wait.until(ExpectedConditions.visibilityOf(captions.get(zeroBasedIndex)));
        return captions.get(zeroBasedIndex).getText();
    }
}
