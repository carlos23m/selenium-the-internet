/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * DragAndDropTest.java
 * --------------------
 * Test class for the Drag and Drop feature at /drag_and_drop.
 *
 * COVERED SCENARIOS:
 *   1. Default state — column A header reads "A", column B header reads "B"
 *   2. After dragging A onto B — headers swap: A shows "B", B shows "A"
 *
 * NOTE ON IMPLEMENTATION:
 *   This test uses JavaScript event simulation instead of Selenium's Actions API.
 *   See DragAndDropPage for the full explanation of why HTML5 drag events require
 *   this approach.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.DragAndDropPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DragAndDropTest extends BaseTest {

    /**
     * BASELINE: Verifies the initial header labels before any drag interaction.
     * This test guards against a regression where the page renders with headers
     * already swapped, which would make the post-drag assertion trivially true.
     */
    @Test
    public void columnsHaveCorrectDefaultHeaders() {
        DragAndDropPage page = new DragAndDropPage(driver());
        page.open();

        Assert.assertEquals(page.getColumnAHeaderText(), "A",
            "Column A should display 'A' before any drag");
        Assert.assertEquals(page.getColumnBHeaderText(), "B",
            "Column B should display 'B' before any drag");
    }

    /**
     * DRAG AND DROP: Verifies that dragging column A onto column B swaps both headers.
     * Both assertions are required: if only A's header were checked, a bug that moves
     * A's content without updating B's label would go undetected.
     */
    @Test
    public void draggingColumnAOntoBSwapsHeaders() {
        DragAndDropPage page = new DragAndDropPage(driver());
        page.open();
        page.dragColumnAOntoColumnB();

        Assert.assertEquals(page.getColumnAHeaderText(), "B",
            "Column A header should read 'B' after dragging A onto B");
        Assert.assertEquals(page.getColumnBHeaderText(), "A",
            "Column B header should read 'A' after dragging A onto B");
    }
}
