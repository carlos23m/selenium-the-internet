/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * BrokenImagesTest.java
 * ---------------------
 * Test class for the Broken Images feature at /broken_images.
 *
 * COVERED SCENARIOS:
 *   1. The page contains more than zero images total
 *   2. At least one image fails to load (naturalWidth === 0)
 *   3. At least one image loads successfully (naturalWidth > 0)
 *
 * WHY TEST BOTH BROKEN AND VALID:
 *   Testing only for broken images could pass trivially if the page had zero images.
 *   Testing only for valid images is not relevant to the page's purpose. Testing
 *   both together proves the JavaScript detection logic works for both outcomes —
 *   a false positive in the JS check would cause all images to appear "broken",
 *   which scenario 3 would catch.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.BrokenImagesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrokenImagesTest extends BaseTest {

    /**
     * TOTAL COUNT: Verifies the page has at least one img element. This baseline is
     * required so that the broken-count and valid-count tests cannot trivially pass
     * on a page that renders no images at all.
     */
    @Test
    public void pageContainsImages() {
        BrokenImagesPage page = new BrokenImagesPage(driver());
        page.open();

        Assert.assertTrue(page.getTotalImageCount() > 0,
            "Page should contain at least one <img> element");
    }

    /**
     * BROKEN IMAGE DETECTION: Filters all img elements by naturalWidth === 0 and
     * asserts at least one is broken. naturalWidth is 0 when the browser could not
     * load the image resource (404, network error, or invalid src). This is the
     * standard technique for detecting image load failures without an HTTP client.
     */
    @Test
    public void pageHasAtLeastOneBrokenImage() {
        BrokenImagesPage page = new BrokenImagesPage(driver());
        page.open();

        Assert.assertTrue(page.getBrokenImageCount() > 0,
            "At least one image should have naturalWidth === 0 (broken/404)");
    }

    /**
     * VALID IMAGE DETECTION: Asserts at least one image loaded successfully (naturalWidth > 0).
     * If the JavaScript check were inverted or broken, all images would be counted as
     * broken — this test catches that false-positive scenario.
     */
    @Test
    public void pageHasAtLeastOneValidImage() {
        BrokenImagesPage page = new BrokenImagesPage(driver());
        page.open();

        Assert.assertTrue(page.getValidImageCount() > 0,
            "At least one image should load successfully (naturalWidth > 0)");
    }
}
