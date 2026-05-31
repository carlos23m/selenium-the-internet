/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * FileUploadTest.java
 * -------------------
 * Test class for the File Upload feature at /upload.
 *
 * COVERED SCENARIOS:
 *   1. Uploading a file shows the "File Uploaded!" success header
 *   2. The uploaded filename displayed on the result page matches the file we uploaded
 *
 * TEST FILE STRATEGY:
 *   A temporary file is created programmatically using java.nio.file.Files so the test
 *   has no dependency on a checked-in fixture file. The absolute path is passed to
 *   the page object's sendKeys() call. The temp file is cleaned up after the test via
 *   Files.deleteIfExists() in a finally block so it does not accumulate across runs.
 */

package com.carlosmendez.theinternet.tests;

import com.carlosmendez.theinternet.base.BaseTest;
import com.carlosmendez.theinternet.pages.FileUploadPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileUploadTest extends BaseTest {

    /**
     * HAPPY PATH: Creates a temp file, uploads it, and asserts the result page
     * shows "File Uploaded!". The finally block guarantees cleanup even if the
     * assertion fails, preventing temp file accumulation between CI runs.
     */
    @Test
    public void uploadingAFileShowsSuccessHeader() throws IOException {
        Path tempFile = Files.createTempFile("selenium-upload-", ".txt");
        try {
            Files.writeString(tempFile, "Selenium file upload test content");

            FileUploadPage page = new FileUploadPage(driver());
            page.open();
            page.uploadFile(tempFile.toAbsolutePath().toString());

            Assert.assertTrue(page.isUploadSuccessful(),
                "Page should show 'File Uploaded!' after a successful upload");
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }

    /**
     * FILENAME VERIFICATION: Confirms the result page echoes back the exact filename.
     * This catches a regression where the upload succeeds but the server uses the
     * wrong name in its response (e.g., a temp name or a sanitized version).
     */
    @Test
    public void uploadedFilenameIsDisplayedOnResultPage() throws IOException {
        Path tempFile = Files.createTempFile("selenium-upload-", ".txt");
        try {
            Files.writeString(tempFile, "Selenium file upload test content");
            String expectedName = tempFile.getFileName().toString();

            FileUploadPage page = new FileUploadPage(driver());
            page.open();
            page.uploadFile(tempFile.toAbsolutePath().toString());

            Assert.assertEquals(page.getUploadedFileName(), expectedName,
                "Result page should display the name of the uploaded file");
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}
