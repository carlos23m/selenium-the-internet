/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * TablesPage.java
 * ---------------
 * Page Object for the Tables page at /tables.
 *
 * PURPOSE:
 *   Encapsulates table traversal and column sorting so tests can read cell values,
 *   count rows, and verify sort behavior without building CSS selectors in test code.
 *
 * TABLE TRAVERSAL:
 *   Tables are addressed by id (table1, table2). Row and column indices are 1-based
 *   to align with CSS nth-child selectors, which are also 1-based. This avoids
 *   off-by-one confusion when building selectors from index arguments.
 *
 * COLUMN SORTING:
 *   Clicking a <th> header triggers client-side sort on that column. Clicking twice
 *   reverses the sort order. Tests can capture the column values before and after
 *   sorting and compare to verify the sort actually reordered the rows.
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

public class TablesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public TablesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BaseTest.BASE_URL + "/tables");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("table1")));
    }

    // 1-based column index
    public List<String> getColumnValues(String tableId, int columnIndex) {
        List<WebElement> cells = driver.findElements(
            By.cssSelector("#" + tableId + " tbody tr td:nth-child(" + columnIndex + ")")
        );
        return cells.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public int getRowCount(String tableId) {
        return driver.findElements(By.cssSelector("#" + tableId + " tbody tr")).size();
    }

    // 1-based row and column indices
    public String getCellText(String tableId, int row, int col) {
        return driver.findElement(
            By.cssSelector("#" + tableId + " tbody tr:nth-child(" + row + ") td:nth-child(" + col + ")")
        ).getText();
    }

    public void clickColumnHeader(String tableId, String headerText) {
        List<WebElement> headers = driver.findElements(By.cssSelector("#" + tableId + " thead th"));
        for (WebElement header : headers) {
            if (header.getText().equalsIgnoreCase(headerText)) {
                header.click();
                return;
            }
        }
    }
}
