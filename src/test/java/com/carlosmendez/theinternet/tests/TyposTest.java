/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * TyposTest.java
 * --------------
 * Test class for the Typos feature at /typos.
 *
 * COVERED SCENARIOS:
 *   1. Paragraph contains the stable word "Sometimes" — true for both typo variants
 *   2. Paragraph contains the stable word "won't" — true for both variants
 *
 * DESIGN NOTE:
 *   The page occasionally transposes characters in its body text. Asserting on exact
 *   equality would fail 50% of the time. Asserting on substrings that are stable
 *   across both variants confirms the paragraph is rendered and contains expected
 *   semantic content, without coupling to the exact character sequence that may vary.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.TyposPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TyposTest extends BaseTest {

    /**
     * STABLE OPENING: Asserts the paragraph starts with "Sometimes" — unchanged in
     * both the correct and typo variants of the sentence. If the paragraph didn't
     * render at all, this would fail and expose a rendering problem rather than a typo.
     */
    @Test
    public void paragraphContainsStableOpeningWord() {
        TyposPage page = new TyposPage(driver());
        page.open();

        Assert.assertTrue(page.getParagraphText().contains("Sometimes"),
            "Paragraph should contain 'Sometimes' regardless of which typo variant is served");
    }

    /**
     * STABLE CLOSING: Asserts the paragraph contains "you won" — the stable root of
     * "you won't" without the apostrophe, which avoids a Unicode straight-vs-curly
     * apostrophe mismatch between the Java string literal and the page's encoded text.
     */
    @Test
    public void paragraphContainsStableClosingPhrase() {
        TyposPage page = new TyposPage(driver());
        page.open();

        Assert.assertTrue(page.getParagraphText().contains("you won"),
            "Paragraph should contain 'you won' regardless of which typo variant is served");
    }
}
