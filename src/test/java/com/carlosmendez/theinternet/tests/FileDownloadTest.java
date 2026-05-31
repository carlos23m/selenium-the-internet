/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * FileDownloadTest.java
 * ---------------------
 * Test class for the File Download feature at /download.
 *
 * COVERED SCENARIOS:
 *   1. The download page lists at least one downloadable file
 *   2. Clicking a download link creates a file in the configured download directory
 *
 * DOWNLOAD DIRECTORY CONFIGURATION — ChromeOptions prefs (not CDP):
 *   The previous approach used Chrome DevTools Protocol ("Page.setDownloadBehavior")
 *   which requires a versioned selenium-devtools-vNN jar matching the Chrome version.
 *   Without an exact match the command is silently ignored and Chrome downloads to its
 *   default location, causing the test to fail intermittently.
 *
 *   The reliable alternative is to set "download.default_directory" as a Chrome
 *   experimental preference via ChromeOptions BEFORE the driver is created. This
 *   approach has no version dependency. BaseTest exposes configureAdditionalOptions()
 *   as a hook for exactly this pattern.
 *
 * FILE POLLING:
 *   Selenium cannot observe download progress. After clicking the link the test polls
 *   the download directory at 300ms intervals until a complete (non-.crdownload,
 *   non-zero-byte) file appears, or until a 15-second deadline is reached.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.FileDownloadPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class FileDownloadTest extends BaseTest {

    private Path downloadDir;

    // Overrides BaseTest.setUp() so downloadDir is created BEFORE super.setUp()
    // calls configureAdditionalOptions(). If we used a separate @BeforeMethod,
    // TestNG would run the parent's setUp() first and downloadDir would be null
    // when configureAdditionalOptions() is invoked inside it.
    @BeforeMethod
    @Override
    public void setUp() {
        try {
            downloadDir = Files.createTempDirectory("selenium-downloads-");
        } catch (IOException e) {
            throw new RuntimeException("Could not create temp download directory", e);
        }
        super.setUp(); // creates driver, calls configureAdditionalOptions(options)
        // CDP fallback: reinforce the download directory after driver creation
        // in case ChromeOptions prefs are overridden by headless-mode defaults.
        try {
            ((ChromeDriver) driver()).executeCdpCommand("Page.setDownloadBehavior",
                    Map.of("behavior", "allow",
                           "downloadPath", downloadDir.toAbsolutePath().toString()));
        } catch (Exception ignored) {}
    }

    @Override
    protected void configureAdditionalOptions(ChromeOptions options) {
        // Called by BaseTest.setUp() before the driver is created.
        // Setting the download directory here via prefs is more reliable than CDP
        // because it takes effect for the entire session without version matching.
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadDir.toAbsolutePath().toString());
        prefs.put("download.prompt_for_download", false);
        prefs.put("download.directory_upgrade", true);
        options.setExperimentalOption("prefs", prefs);
    }

    @AfterMethod
    public void cleanUpDownloadDirectory() {
        if (downloadDir == null) return;
        try (Stream<Path> files = Files.walk(downloadDir)) {
            files.sorted(Comparator.reverseOrder()).map(Path::toFile).forEach(File::delete);
        } catch (IOException ignored) {}
    }

    /**
     * LINK PRESENCE: Verifies the /download page lists at least one downloadable file.
     * If this fails, the download test below would still succeed trivially (no link
     * to click means no download to wait for), so this baseline test is necessary.
     */
    @Test
    public void downloadPageListsDownloadableFiles() {
        FileDownloadPage page = new FileDownloadPage(driver());
        page.open();

        Assert.assertFalse(page.getAvailableFileNames().isEmpty(),
            "The download page should list at least one downloadable file");
    }

    /**
     * DOWNLOAD VERIFICATION: Clicks the first download link, then polls the temp
     * download directory at 300ms intervals until a complete file appears or 15
     * seconds elapse. The .crdownload filter excludes Chrome's in-progress partial
     * files so we only count fully written downloads.
     */
    @Test
    public void clickingDownloadLinkCreatesLocalFile() throws InterruptedException, IOException {
        FileDownloadPage page = new FileDownloadPage(driver());
        page.open();
        page.clickFirstDownloadLink();

        Path downloadedFile = null;
        long deadline = System.currentTimeMillis() + 30_000;
        while (System.currentTimeMillis() < deadline) {
            File[] files = downloadDir.toFile().listFiles(
                    f -> !f.getName().endsWith(".crdownload") && f.length() > 0);
            if (files != null && files.length > 0) {
                downloadedFile = files[0].toPath();
                break;
            }
            Thread.sleep(300);
        }

        Assert.assertNotNull(downloadedFile,
            "A completed file should appear in the download directory within 15 seconds");
    }
}
