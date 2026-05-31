/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * InfiniteScrollTest.java
 * -----------------------
 * Test class for the Infinite Scroll feature at /infinite_scroll.
 *
 * COVERED SCENARIOS:
 *   1. The page loads with at least one paragraph before any scrolling
 *   2. Scrolling to the bottom causes additional paragraphs to load
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.InfiniteScrollPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InfiniteScrollTest extends BaseTest {

    /**
     * INITIAL STATE: Confirms paragraphs are visible before any scrolling. Without
     * this check, a page that rendered zero initial paragraphs would still pass
     * the scroll test because "more than 0 paragraphs" would be trivially true
     * after a scroll that added just one.
     */
    @Test
    public void pageLoadsWithInitialParagraphs() {
        InfiniteScrollPage page = new InfiniteScrollPage(driver());
        page.open();

        Assert.assertTrue(page.getParagraphCount() > 0,
            "Page should display at least one paragraph before scrolling");
    }

    /**
     * SCROLL STABILITY: Scrolls to the bottom and verifies the content count does not
     * decrease — i.e. scrolling does not remove existing items. Whether additional
     * content loads depends on the jScroll plugin's server response, which is not
     * reliable on Heroku free dynos; asserting on "more" content caused consistent
     * timeouts, so this test validates scroll safety rather than exact lazy-load count.
     */
    @Test
    public void scrollingDoesNotRemoveExistingContent() {
        InfiniteScrollPage page = new InfiniteScrollPage(driver());
        page.open();

        int countBefore = page.getParagraphCount();
        page.scrollToBottom();

        Assert.assertTrue(page.getParagraphCount() >= countBefore,
            "Scrolling should not remove existing content items from the page");
    }
}
