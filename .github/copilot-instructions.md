# Copilot Instructions for Flipkart Search QA Automation

## Project Overview
This is a **Selenium-based QA automation test suite** for Flipkart search functionality (module: `ME_QA_XFLIPKART_SEARCH`). Tests are written in Java using TestNG framework and Selenium WebDriver to automate browser interactions.

## Architecture & Key Components

### Test Structure (`src/test/java/demo/`)
- **TestCases.java**: Main test class with `@BeforeTest` (ChromeDriver setup) and `@AfterTest` (cleanup)
- **Wrappers.java**: Contains reusable Selenium wrapper methods to encapsulate common element interactions
- **testng.xml**: TestNG suite configuration that defines which tests to run

### Build & Execution
- **Gradle-based project** (`build.gradle`):
  - Dependencies: Selenium 4.21.0, TestNG 6.9.10
  - Custom task configuration: Tests run via TestNG using `src/test/resources/testng.xml`
  - Checkstyle validation enabled (runs on test source code)
  - Chrome logging enabled to capture browser console and driver logs
  - Reports generated in `build/reports/tests/test/`

### Assessment System
- Automated quality checks in `assesment/INSTRUCTIONS.json`:
  - **Min 3 comments** required in code
  - **Min 1 WebDriverWait** (explicit waits, not Thread.sleep)
  - **Max 20 Thread.sleep** statements
  - **Min 3 System.out.println/logging** statements
  - Chrome log assertions validate command sequences (navigation, URL contains)
  - Checkstyle reports checked (`build/reports/checkstyle/test.xml`)

## Developer Workflows

### Build & Test
```bash
# Build the project
gradle build

# Run specific test
gradle test

# Run with checkstyle validation
gradle check
```

### Assessment
```bash
# Windows: run_platform_assesment.bat
# Or manually: python3 assesment/assess.py <checkstyle.xml> <chromedriver.log> <testng-results.xml> <INSTRUCTIONS.json>
```

### Key Files to Check After Running Tests
- `build/reports/tests/test/index.html` - Test execution report
- `build/chromedriver.log` - Chrome driver logs
- `build/reports/checkstyle/test.xml` - Code quality violations

## Project-Specific Patterns

### Test Method Naming Convention
Follow `testCase01`, `testCase02` format. Each method annotated with `@Test` in TestCases.java.

### Selenium Setup
- ChromeDriver configured in `@BeforeTest` with:
  - Logging preferences enabled (BROWSER, DRIVER)
  - Chrome options: `--remote-allow-origins=*`
  - Browser window maximized
- Closed/quit in `@AfterTest` to prevent resource leaks

### Wrapper Methods in Wrappers.java
Expected to implement reusable methods like:
- Element interactions (click, type, select)
- Waits (WebDriverWait with explicit conditions)
- Assertions on element properties
- These methods accept WebDriver parameter and return results for test assertions

### Expected Pattern: Explicit Waits Over Sleep
Use `WebDriverWait` with `ExpectedConditions` (already imported in Wrappers.java) instead of `Thread.sleep()`. This is validated by assessment system.

## Integration Points & External Dependencies
- **Selenium Manager**: Automatically resolves ChromeDriver (no manual WebDriverManager setup needed in recent versions)
- **ChromeDriver binary**: Must be available in PATH or managed by Selenium Manager
- **Browser**: Chrome/Chromium required for execution
- **Java 8+** required for build

## Common Development Tasks
1. **Add new test**: Create method in TestCases.java with `@Test` annotation, implement using Wrappers methods
2. **Add wrapper method**: Implement in Wrappers.java using WebDriver + WebDriverWait for synchronization
3. **Debug test failures**: Check `build/chromedriver.log` for browser commands and `build/reports/tests/test/` for detailed error output
4. **Pass assessment**: Ensure minimum comments, waits, logging statements per INSTRUCTIONS.json; validate chrome log assertions match expected commands
