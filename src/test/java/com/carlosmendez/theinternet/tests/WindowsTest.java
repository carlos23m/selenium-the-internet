/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * WindowsTest.java
 * ----------------
 * Test class for the Multiple Windows feature at /windows.
 *
 * COVERED SCENARIOS:
 *   1. New window opens  — clicking the link opens a second browser window
 *   2. Content verified  — the new window contains the expected "New Window" heading
 *   3. Switch back works — after reading the new window, driver focus returns to the main window
 *
 * WHY THREE SCENARIOS:
 *   Multi-window handling has three distinct failure points: the window may not open,
 *   the content may be wrong, or the driver may fail to switch back. Isolating each
 *   concern into its own assertion (or test) makes failures immediately diagnostic.
 *   Here all three are covered in a single test because they form a natural sequential
 *   flow where each step depends on the previous — splitting them would require
 *   duplicating setup that is already order-dependent.
 *
 * WINDOW HANDLE MANAGEMENT:
 *   The main window handle is captured in WindowsPage.open() before the new window
 *   is triggered. This avoids any ambiguity about which handle belongs to which window
 *   when the driver's getWindowHandles() set contains two entries.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.WindowsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WindowsTest extends BaseTest {

    /**
     * MULTI-WINDOW FLOW: Clicks the "Click Here" link (opens a new window), switches
     * to it, reads the heading, then switches back. Three assertions in sequence verify
     * three orthogonal concerns — window opened (implicit in switchToNewWindow succeeding),
     * content is correct, and driver context is restored. Each would fail for a different
     * root cause, making the test diagnostic without needing to split it into three tests.
     */
    @Test
    public void newWindowOpensWithCorrectContentAndDriverCanSwitchBack() {
        WindowsPage windowsPage = new WindowsPage(driver());
        windowsPage.open();

        String mainUrl = driver().getCurrentUrl();

        windowsPage.clickOpenNewWindowLink();
        windowsPage.switchToNewWindow();

        Assert.assertEquals(
            windowsPage.getNewWindowHeadingText(),
            "New Window",
            "New window should display the 'New Window' heading"
        );

        windowsPage.switchBackToMainWindow();

        Assert.assertEquals(
            driver().getCurrentUrl(),
            mainUrl,
            "After switching back, driver should be focused on the original window"
        );
    }
}
