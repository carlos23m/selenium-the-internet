/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * TablesTest.java
 * ---------------
 * Test class for the Tables feature at /tables.
 *
 * COVERED SCENARIOS:
 *   1. Table 1 has exactly 4 data rows
 *   2. A specific cell value can be read by row and column index
 *   3. Clicking the "Last Name" header sorts the column alphabetically
 *
 * TABLE STRUCTURE (table1):
 *   Columns (1-based): 1=Last Name, 2=First Name, 3=Email, 4=Due, 5=Web Site, 6=Action
 *   Rows: Smith, Bach, Doe, Conway (4 rows total)
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.TablesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class TablesTest extends BaseTest {

    /**
     * ROW COUNT: Verifies the tbody contains exactly 4 data rows. Catching a row-count
     * regression matters because adding or removing a row in the template would
     * silently break downstream tests that rely on a specific row being at a fixed index.
     */
    @Test
    public void table1HasFourDataRows() {
        TablesPage page = new TablesPage(driver());
        page.open();

        Assert.assertEquals(page.getRowCount("table1"), 4,
            "Table 1 should contain exactly 4 data rows");
    }

    /**
     * CELL READ: Reads row 1, column 1 (Last Name) and asserts it equals "Smith".
     * This confirms that 1-based nth-child indexing in the CSS selector is correct
     * and that the table's data is stable and in the documented order.
     */
    @Test
    public void specificCellValueCanBeReadByIndex() {
        TablesPage page = new TablesPage(driver());
        page.open();

        Assert.assertEquals(page.getCellText("table1", 1, 1), "Smith",
            "First row, first column of table1 should be 'Smith'");
    }

    /**
     * SORT: Captures the Last Name column before clicking the header, clicks it,
     * then asserts two things: (1) the order changed from the original, and (2) the
     * resulting order is alphabetically sorted A-Z. Both assertions are needed —
     * (1) alone would pass if the sort was a no-op on already-sorted data, and
     * (2) alone would pass if the column happened to already be sorted before the click.
     */
    @Test
    public void clickingLastNameHeaderSortsColumnAlphabetically() {
        TablesPage page = new TablesPage(driver());
        page.open();

        List<String> before = page.getColumnValues("table1", 1);
        page.clickColumnHeader("table1", "Last Name");
        List<String> after = page.getColumnValues("table1", 1);

        Assert.assertNotEquals(after, before,
            "Sort should change the row order of the Last Name column");
        Assert.assertEquals(after, after.stream().sorted().toList(),
            "Last Name column should be sorted A-Z after clicking the header");
    }
}
