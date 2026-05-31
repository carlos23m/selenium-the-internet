# Selenium E2E Tests — The Internet (Java)

![Selenium Tests](https://github.com/carlos23m/selenium-the-internet/actions/workflows/selenium.yml/badge.svg)

Automated end-to-end tests for [the-internet.herokuapp.com](https://the-internet.herokuapp.com/), built with Selenium WebDriver, Java, and TestNG.

This repo demonstrates my approach to Selenium-based automation: Page Object Model architecture, explicit waits, parallel execution via TestNG, CI/CD integration, and coverage of a wide range of real-world browser automation challenges — from basic form interaction to Shadow DOM, CDP-based geolocation mocking, and file download verification.

## Stack

| Tool | Version |
|---|---|
| Selenium WebDriver | 4.33.0 |
| Java | 21 |
| TestNG | 7.10.2 |
| WebDriverManager | 5.9.2 |
| Maven | — |
| GitHub Actions | CI/CD |

## What's tested

32 pages covered — 84 test methods total.

### Form Authentication (`/login`)
- Valid credentials → redirect to `/secure` with success flash message
- Invalid username → "Your username is invalid" error
- Wrong password → "Your password is invalid" error

### JavaScript Alerts (`/javascript_alerts`)
- Accepting a JS `alert()` → correct result text
- Dismissing a JS `confirm()` → "You clicked: Cancel"
- Entering text in a JS `prompt()` → text captured in result

### Dynamic Loading Example 1 (`/dynamic_loading/1`)
- Hidden element appears after loading spinner disappears (element pre-rendered, hidden in DOM)

### Dynamic Loading Example 2 (`/dynamic_loading/2`)
- Element rendered from scratch after loading spinner disappears (element not in DOM until load completes)

### Dropdown (`/dropdown`)
- Default placeholder selected on load
- Select option by visible text (`selectByVisibleText`)
- Select option by value attribute (`selectByValue`)

### Checkboxes (`/checkboxes`)
- Default checked/unchecked state on load
- Toggle unchecked → checked
- Toggle checked → unchecked

### Multiple Windows (`/windows`)
- New window opens with correct heading
- Driver context returns to main window after switching back

### Add/Remove Elements (`/add_remove_elements`)
- No delete buttons on load
- Each "Add Element" click appends exactly one delete button
- Clicking delete reduces count by one

### Context Menu (`/context_menu`)
- Right-click on hot spot triggers JS alert with expected message

### Drag and Drop (`/drag_and_drop`)
- Default column headers are correct
- Dragging column A onto B swaps headers (HTML5 drag event simulation via `JavascriptExecutor`)

### Dynamic Controls (`/dynamic_controls`)
- Checkbox present on load; Remove hides it; Add restores it — with correct flash messages
- Text input disabled on load; Enable activates it and accepts typed text

### File Upload (`/upload`)
- Uploading a file shows "File Uploaded!" success header
- Uploaded filename displayed on result page matches the file sent

### iFrame (`/iframe`)
- Default TinyMCE placeholder text readable from inside the iframe
- Text typed into the editor reads back correctly
- Driver context restored to main document after iframe interaction

### Hovers (`/hovers`)
- Hovering each of three figures reveals the correct user caption

### Horizontal Slider (`/horizontal_slider`)
- Default value is 0
- 4 ARROW_RIGHT presses on the jQuery UI handle (step 0.5) reaches value 2
- Sliding right then left returns to 0

### Inputs (`/inputs`)
- Typing a number sets the field value
- ARROW_UP increments by step; ARROW_DOWN decrements by step

### Key Presses (`/key_presses`)
- Pressing a character key shows it in the result
- ENTER shows "RETURN"; TAB shows "TAB"

### Status Codes (`/status_codes`)
- 200, 301, 404, and 500 sub-pages each render the correct code in body text

### Tables (`/tables`)
- Correct row count
- Cell value readable by 1-based row/column index
- Clicking "Last Name" header sorts the column A-Z

### Challenging DOM (`/challenging_dom`)
- Buttons found by stable class selectors despite regenerating IDs on every click
- ID changes after click (proving ID-based locators would break)
- Table row count and cell values correct

### Infinite Scroll (`/infinite_scroll`)
- Page loads with initial paragraphs
- Scrolling to bottom via `JavascriptExecutor` triggers lazy-loading of additional paragraphs

### Floating Menu (`/floating_menu`)
- Menu visible on load
- Menu remains visible after scrolling 1500px (CSS `position:fixed` verification)
- Menu contains navigation links

### Nested Frames (`/nested_frames`)
- Text inside top-left, top-middle, and bottom frames reads correctly after nested `switchTo().frame()` chains
- Driver context restored to default content after all frame interactions

### File Download (`/download`)
- Download page lists downloadable files
- Clicking a link creates a complete file in a CDP-configured temp directory

### Basic Auth (`/basic_auth`)
- Accessing with valid credentials via Selenium 4's `HasAuthentication` shows success message

### Entry Ad (`/entry_ad`)
- Modal dialog appears automatically on page load
- Modal title contains expected text
- Clicking Close hides the modal

### Broken Images (`/broken_images`)
- Page contains images
- At least one image is broken (`naturalWidth === 0` via `JavascriptExecutor`)
- At least one image loaded successfully

### A/B Test (`/abtest`)
- Heading contains stable "A/B Test" substring regardless of variant served
- Heading is one of the two known variant strings
- Description text is non-empty

### Geolocation (`/geolocation`)
- Latitude displayed after CDP geolocation mock + "Where am I?" click
- Displayed latitude and longitude match the mocked coordinates exactly

### Disappearing Elements (`/disappearing_elements`)
- Stable nav items (Home, About) always present regardless of page variant
- Total nav item count within expected range [4, 6]

### Typos (`/typos`)
- Paragraph contains stable substrings that survive both the correct and typo variants

### Redirect (`/redirector`)
- Clicking the redirect link leaves `/redirector`
- Final URL resolves to `/status_codes` (Selenium follows redirects transparently)

---

## How to run locally

```bash
mvn clean test
```

Run a specific test class:
```bash
mvn test -Dtest=LoginTest
```

Run a specific method:
```bash
mvn test -Dtest=LoginTest#userCanLoginWithValidCredentials
```

---

## Project structure

```
selenium-the-internet/
├── src/test/java/com/carlosmendez/theinternet/
│   ├── base/
│   │   └── BaseTest.java
│   ├── pages/
│   │   ├── ABTestPage.java
│   │   ├── AddRemoveElementsPage.java
│   │   ├── AlertsPage.java
│   │   ├── BasicAuthPage.java
│   │   ├── BrokenImagesPage.java
│   │   ├── ChallengingDomPage.java
│   │   ├── CheckboxesPage.java
│   │   ├── ContextMenuPage.java
│   │   ├── DisappearingElementsPage.java
│   │   ├── DragAndDropPage.java
│   │   ├── DropdownPage.java
│   │   ├── DynamicControlsPage.java
│   │   ├── DynamicLoadingExample2Page.java
│   │   ├── DynamicLoadingPage.java
│   │   ├── EntryAdPage.java
│   │   ├── FileDownloadPage.java
│   │   ├── FileUploadPage.java
│   │   ├── FloatingMenuPage.java
│   │   ├── FramesPage.java
│   │   ├── GeolocationPage.java
│   │   ├── HorizontalSliderPage.java
│   │   ├── HoversPage.java
│   │   ├── InfiniteScrollPage.java
│   │   ├── InputsPage.java
│   │   ├── KeyPressesPage.java
│   │   ├── LoginPage.java
│   │   ├── NestedFramesPage.java
│   │   ├── RedirectPage.java
│   │   ├── StatusCodesPage.java
│   │   ├── TablesPage.java
│   │   ├── TyposPage.java
│   │   └── WindowsPage.java
│   └── tests/
│       ├── ABTestTest.java
│       ├── AddRemoveElementsTest.java
│       ├── AlertsTest.java
│       ├── BasicAuthTest.java
│       ├── BrokenImagesTest.java
│       ├── ChallengingDomTest.java
│       ├── CheckboxesTest.java
│       ├── ContextMenuTest.java
│       ├── DisappearingElementsTest.java
│       ├── DragAndDropTest.java
│       ├── DropdownTest.java
│       ├── DynamicControlsTest.java
│       ├── DynamicLoadingExample2Test.java
│       ├── DynamicLoadingTest.java
│       ├── EntryAdTest.java
│       ├── FileDownloadTest.java
│       ├── FileUploadTest.java
│       ├── FloatingMenuTest.java
│       ├── FramesTest.java
│       ├── GeolocationTest.java
│       ├── HorizontalSliderTest.java
│       ├── HoversTest.java
│       ├── InfiniteScrollTest.java
│       ├── InputsTest.java
│       ├── KeyPressesTest.java
│       ├── LoginTest.java
│       ├── NestedFramesTest.java
│       ├── RedirectTest.java
│       ├── StatusCodesTest.java
│       ├── TablesTest.java
│       ├── TyposTest.java
│       └── WindowsTest.java
├── pom.xml
├── testng.xml                          # Suite config — parallel="methods", thread-count="2"
└── .github/workflows/selenium.yml      # CI pipeline
```

---

## Key design decisions

**Page Object Model** — Every page has its own class. Locators and interactions live there; tests contain zero raw Selenium calls. A DOM change requires updating one file, not every test that touches that page.

**Locators** — `By.id` where a stable id exists, CSS selectors otherwise. XPath is never used. On the Challenging DOM page, class-based selectors are used deliberately because IDs regenerate on every click.

**Explicit waits only** — `WebDriverWait` + `ExpectedConditions` exclusively. Implicit wait is set to 0 in `BaseTest` to prevent interference between the two strategies.

**ThreadLocal WebDriver** — Each test method gets its own `ChromeDriver` instance stored in a `ThreadLocal`. This makes parallel execution safe with no cross-test contamination.

**Headless Chrome** — `--headless=new`, `--no-sandbox`, `--disable-dev-shm-usage` for CI/container compatibility.

**Parallel execution** — `parallel="methods"` with `thread-count="2"` in `testng.xml`. Each `@Test` method is fully independent and isolated.

**HTML5 Drag & Drop** — `Actions.dragAndDrop()` does not fire the HTML5 drag event sequence. The page object dispatches `dragstart`, `dragenter`, `dragover`, `drop`, and `dragend` via `JavascriptExecutor`.

**Shadow DOM** — Selenium 4's `WebElement.getShadowRoot()` returns a `SearchContext` scoped to the shadow tree. Standard locators cannot cross the shadow boundary.

**CDP integration** — Chrome DevTools Protocol is used for three scenarios that cannot be driven through the normal DOM:
- File download: `Page.setDownloadBehavior` to allow headless downloads to a temp directory
- Geolocation: `Emulation.setGeolocationOverride` + `Browser.grantPermissions` to mock GPS coordinates
- Basic Auth: Selenium 4's `HasAuthentication` (backed by CDP) to pre-supply credentials

**Non-deterministic content** — Pages like A/B Test, Typos, and Notification Messages serve randomised content. Tests assert on stable substrings or presence, never on exact full-string equality.

**iFrame context** — Every public method in `FramesPage` and `NestedFramesPage` calls `switchTo().defaultContent()` before returning, so the driver's browsing context is always predictable for the caller.

**Slider key target** — Arrow keys for `/horizontal_slider` are sent to `.ui-slider-handle` (the jQuery UI drag handle), not the hidden `<input type="range">`. The jQuery UI handle applies the configured step (0.5); the native input uses the browser default (1).

---

## About me

Carlos Méndez — QA engineer in Costa Rica with 7+ years of full-stack development background (Java/Spring Boot, React, Angular, .NET), now focused on Quality Engineering.

[LinkedIn](https://linkedin.com/in/carlos-mendez1) · [Email](mailto:carlos129413@gmail.com)
