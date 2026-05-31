/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * GeolocationTest.java
 * --------------------
 * Test class for the Geolocation feature at /geolocation.
 *
 * COVERED SCENARIOS:
 *   1. After mocking coordinates and clicking "Where am I?", latitude is displayed
 *   2. The displayed latitude value matches the mocked value
 *   3. The displayed longitude value matches the mocked value
 *
 * MOCKED COORDINATES:
 *   Latitude 9.9281, Longitude -84.0907 — San José, Costa Rica.
 *   Using real coordinates keeps the test meaningful; the exact values don't matter
 *   as long as they are valid WGS84 coordinates (lat ∈ [-90, 90], lng ∈ [-180, 180]).
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.GeolocationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GeolocationTest extends BaseTest {

    private static final double MOCK_LAT = 9.9281;
    private static final double MOCK_LNG = -84.0907;

    /**
     * DISPLAY CHECK: Clicks "Where am I?" after mocking coordinates and asserts the
     * latitude element is non-empty. This is a weaker assertion than exact-match —
     * it confirms the geolocation callback fired and the page rendered the result,
     * without coupling to the exact string format of the coordinate display.
     */
    @Test
    public void latitudeIsDisplayedAfterClickingWhereAmI() {
        GeolocationPage page = new GeolocationPage(driver());
        page.open();
        page.mockCoordinates(MOCK_LAT, MOCK_LNG);
        page.clickWhereAmI();

        Assert.assertFalse(page.getLatitudeText().isEmpty(),
            "Latitude value should be displayed after clicking 'Where am I?'");
    }

    /**
     * LATITUDE ACCURACY: Asserts the displayed latitude string matches the mocked value
     * exactly. This proves the CDP override is working end-to-end — the mock value
     * reached the browser's geolocation API, the page's callback received it, and the
     * DOM was updated with the correct number.
     */
    @Test
    public void displayedLatitudeMatchesMockedValue() {
        GeolocationPage page = new GeolocationPage(driver());
        page.open();
        page.mockCoordinates(MOCK_LAT, MOCK_LNG);
        page.clickWhereAmI();

        Assert.assertEquals(page.getLatitudeText(), String.valueOf(MOCK_LAT),
            "Displayed latitude should match the CDP-mocked coordinate");
    }

    /**
     * LONGITUDE ACCURACY: Symmetric counterpart to the latitude test. Longitude and
     * latitude are separate fields in the Geolocation API and on the page — testing
     * both independently ensures neither is accidentally swapped or truncated.
     */
    @Test
    public void displayedLongitudeMatchesMockedValue() {
        GeolocationPage page = new GeolocationPage(driver());
        page.open();
        page.mockCoordinates(MOCK_LAT, MOCK_LNG);
        page.clickWhereAmI();

        Assert.assertEquals(page.getLongitudeText(), String.valueOf(MOCK_LNG),
            "Displayed longitude should match the CDP-mocked coordinate");
    }
}
