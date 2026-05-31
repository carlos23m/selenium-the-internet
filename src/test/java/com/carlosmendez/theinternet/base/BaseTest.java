/*
 * Designed and created by Carlos Mendez - www.linkedin.com/in/carlos-mendez1 - CR - 2026
 *
 * BaseTest.java
 * -------------
 * Abstract base class inherited by every test class in this suite.
 *
 * PURPOSE:
 *   Centralizes WebDriver lifecycle (create before each test, quit after each test)
 *   so that individual test classes stay focused on behavior, not infrastructure.
 *   This is the standard approach in professional Selenium frameworks — one place
 *   to change browser config, flags, or timeout strategy for the entire suite.
 *
 * INHERITANCE:
 *   All test classes extend BaseTest. TestNG's @BeforeMethod and @AfterMethod
 *   annotations are inherited automatically — subclasses do NOT need to declare
 *   their own setup/teardown methods.
 *
 * HEADLESS MODE:
 *   Chrome runs in headless mode (--headless=new) so tests execute in CI
 *   environments (GitHub Actions, Docker) that have no display server.
 *   The --no-sandbox and --disable-dev-shm-usage flags prevent Chrome from
 *   crashing inside Linux containers with limited shared memory.
 *
 * IMPLICIT WAIT = 0 (deliberate design decision):
 *   Implicit waits are global — Selenium applies them to every findElement() call
 *   across the entire driver session. When combined with explicit waits
 *   (WebDriverWait / ExpectedConditions), the two strategies interfere and can
 *   produce unexpected timeouts or mask real timing bugs.
 *   Setting implicit wait to 0 forces all waiting to be explicit and intentional,
 *   declared at the specific interaction point in each Page Object.
 *
 * EXTENSION HOOK — configureAdditionalOptions():
 *   Subclasses that need custom ChromeOptions (e.g. download directory prefs) can
 *   override configureAdditionalOptions(ChromeOptions). The hook is called inside
 *   setUp() after the standard flags are applied and before the driver is created,
 *   so the options take effect for that test's entire browser session.
 */

package com.carlosmendez.theinternet.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    private final ThreadLocal<WebDriver> driverHolder = new ThreadLocal<>();

    protected WebDriver driver() { return driverHolder.get(); }

    // Base URL for the-internet.herokuapp.com — defined once here so it never
    // gets hardcoded across individual page objects or test classes
    public static final String BASE_URL = "https://the-internet.herokuapp.com";

    /**
     * Runs before EACH @Test method.
     * WebDriverManager automatically downloads and configures the correct
     * ChromeDriver binary for the installed Chrome version — no manual driver
     * management or PATH configuration needed, locally or in CI.
     */
    @BeforeMethod
    public void setUp() {
        // Automatically resolves and caches the ChromeDriver binary
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        // Run without a GUI — required for CI pipelines (GitHub Actions, Docker)
        options.addArguments("--headless=new");

        // Fixed viewport so element positions are consistent across machines
        options.addArguments("--window-size=1920,1080");

        // Required in Linux containers: Chrome's sandbox needs setuid, which is
        // unavailable in most CI environments without root — disabling it is safe here
        options.addArguments("--no-sandbox");

        // Prevents Chrome from using /dev/shm (shared memory), which is too small
        // in many container environments and causes random crashes
        options.addArguments("--disable-dev-shm-usage");

        // Allow subclasses to inject additional options (e.g. download directory)
        // before the driver is created, so prefs take effect for the full session.
        configureAdditionalOptions(options);

        ChromeDriver chromeDriver = new ChromeDriver(options);
        chromeDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        driverHolder.set(chromeDriver);
    }

    /**
     * Extension hook for subclasses that need custom ChromeOptions.
     * Override this method to add experimental prefs or extra arguments.
     * The default implementation is a no-op.
     */
    protected void configureAdditionalOptions(ChromeOptions options) {
        // no-op — subclasses override as needed
    }

    /**
     * Runs after EACH @Test method, whether the test passed or failed.
     * The null check guards against the unlikely case where ChromeDriver
     * itself failed to initialize in setUp().
     */
    @AfterMethod
    public void tearDown() {
        WebDriver d = driverHolder.get();
        if (d != null) {
            d.quit();
            driverHolder.remove();
        }
    }
}
