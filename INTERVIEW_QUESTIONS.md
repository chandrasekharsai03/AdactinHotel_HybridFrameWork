# Interview Questions & Answers - Adactin Hotel Hybrid Automation Framework

## Core Framework Questions

### Q1: What is the architecture of your Hybrid Automation Framework?
**A:** The framework combines Page Object Model, Data-Driven, and Keyword-Driven approaches with Cucumber BDD. It uses:
- **Presentation Layer**: Cucumber Feature Files (Gherkin syntax)
- **Glue Layer**: Step Definitions that map Gherkin steps to Java methods
- **Business Layer**: Page Object classes encapsulating page elements and actions
- **Data Layer**: Excel files for test data, config.properties for settings
- **Driver Layer**: ThreadLocal WebDriver with Factory Pattern for browser management
- **Reporting Layer**: Extent Reports and Allure Reports with screenshots

### Q2: How did you implement parallel test execution?
**A:** Using TestNG's parallel attribute in testng.xml (`parallel="tests"`), combined with ThreadLocal<WebDriver> in DriverManager. Each thread gets its own isolated browser instance. Cucumber scenarios are also parallelized via `@DataProvider(parallel = true)` in the TestRunner.

### Q3: Explain the Page Object Model implementation.
**A:** Each page (Login, Registration, SearchHotel, etc.) has a corresponding Java class in the `pages` package. Elements are annotated with `@FindBy` and initialized via `PageFactory.initElements()`. Methods represent user actions on that page (e.g., `login()`, `searchHotel()`).

### Q4: How does the Keyword-Driven framework work?
**A:** `ActionEngine.java` defines reusable keywords (OpenBrowser, Navigate, EnterText, Click, etc.). `KeywordExecutor.java` reads keyword sequences from Excel sheets and executes them dynamically using a switch-case, enabling non-technical users to create test cases.

### Q5: How do you handle test data?
**A:** Using Apache POI, `ExcelUtils.java` reads test data from Excel files (LoginData.xlsx, HotelBookingData.xlsx). Data is returned as `List<Map<String, String>>` for flexible access. A `TestDataGenerator.java` class auto-generates these Excel files.

## Design Patterns

### Q6: Which design patterns are used in this framework?
**A:** 
1. **Singleton** - ConfigReader for centralized configuration
2. **Factory** - DriverFactory for browser instance creation
3. **Page Factory** - @FindBy annotations for element initialization
4. **ThreadLocal** - DriverManager for thread-safe parallel execution
5. **Builder** - TestData generation using map builders
6. **Facade** - Page classes providing simplified interfaces

### Q7: Why ThreadLocal for WebDriver?
**A:** ThreadLocal provides thread-safety during parallel execution. Each thread gets its own WebDriver instance, preventing shared state issues like overlapping sessions or element interference.

## Selenium & WebDriver

### Q8: How do you handle waits in the framework?
**A:** `WaitUtils.java` provides multiple wait strategies:
- **Explicit Waits**: `waitForElementVisible()`, `waitForElementClickable()`
- **Fluent Waits**: `waitWithFluentLocator()` with custom polling and exception ignoring
- **Page Load Waits**: `waitForPageLoad()` using document.readyState
- **Custom Waits**: `waitAndClick()`, `waitAndSendKeys()` combining visibility and action waits

### Q9: How do you capture screenshots on failure?
**A:** `ScreenshotUtils.java` uses `TakesScreenshot` interface. On test failure, the `Hooks.java` @After method captures a screenshot, attaches it to Extent Reports and Allure Reports, and saves it to the screenshots directory with a timestamp.

### Q10: How do you handle cross-browser testing?
**A:** Browser is configured in `config.properties` and passed via `-Dbrowser` Maven parameter. `DriverFactory.java` uses Factory Pattern to create Chrome, Firefox, or Edge drivers. WebDriverManager handles driver binaries automatically.

## Cucumber BDD

### Q11: How is Cucumber integrated with TestNG?
**A:** Using `AbstractTestNGCucumberTests` which bridges Cucumber with TestNG. The `@CucumberOptions` annotation defines feature paths, glue code, plugins, and tag filters. TestNG handles parallel execution, listeners, and suite configuration.

### Q12: How do you manage test data in Cucumber?
**A:** Using Scenario Outline with Examples tables for positive/negative data sets. For complex data, Excel files are read via `ExcelUtils` in step definitions, enabling data-driven testing within BDD.

## Reporting

### Q13: What reporting mechanisms are implemented?
**A:** Dual reporting:
1. **Extent Reports**: Rich HTML reports with charts, test timelines, screenshots, environment info. Generated via `ExtentManager.java`.
2. **Allure Reports**: Interactive web reports with categories, severity, steps, and attachments. Integrated via `allure-cucumber7jvm` and `AllureManager.java`.

### Q14: How do you integrate reporting with CI/CD?
**A:** In Jenkins pipeline, reports are generated post-execution and archived as artifacts. In GitHub Actions, Allure reports are published to GitHub Pages via `peaceiris/actions-gh-pages` action.

## CI/CD

### Q15: Explain the Jenkins pipeline.
**A:** The Jenkinsfile defines a pipeline with stages: Checkout, Clean, Maven Build, Execute Tests (parameterized by suite/browser/threads), Generate Allure Report, and Archive Reports. It uses declarative syntax with post-build actions for success/failure notifications.

### Q16: Explain the GitHub Actions workflow.
**A:** `.github/workflows/maven.yml` defines a CI/CD pipeline triggered on push/PR to main/develop. It runs tests across Chrome, Firefox, Edge in parallel matrix, generates Allure reports, and publishes them to GitHub Pages. Supports manual workflow_dispatch with suite/browser parameters.

## Framework Design

### Q17: How is logging implemented?
**A:** Log4j2 with two appenders: ConsoleAppender (real-time console output) and RollingFileAppender (file-based with rotation at 10MB). `LogUtils.java` provides a static wrapper with methods like `info()`, `error()`, `debug()`, `startTestCase()`, `endTestCase()`.

### Q18: How do you handle configuration management?
**A:** `ConfigReader.java` (Singleton) loads `config.properties` containing URL, browser, timeouts, execution mode, and environment settings. Properties are cached and accessed via type-safe getters.

### Q19: What exception handling strategy is used?
**A:** Custom `FrameworkException` extends RuntimeException. All utility methods throw FrameworkException with descriptive messages. Cucumber @After hooks catch failures, log them, capture screenshots, and continue execution. RetryAnalyzer retries failed tests up to 2 times.

### Q20: How would you add a new test module?
**A:** 
1. Create a Feature file in `src/test/resources/features/`
2. Create a Page Object class in `src/main/java/com/adactin/pages/`
3. Create Step Definitions in `src/test/java/com/adactin/stepdefinitions/`
4. Add test data in Excel files if needed
5. Tag scenarios appropriately (@Smoke, @Regression, @Sanity)
6. Run via existing test suites

## Troubleshooting

### Q21: Tests fail intermittently. How do you handle flakiness?
**A:** 
- Explicit waits instead of Thread.sleep()
- FluentWait with polling and ignored exceptions
- RetryAnalyzer for automatic retry (max 2 attempts)
- JavaScriptUtils.click() as fallback for ElementClickInterceptedException
- Proper synchronization in waitForPageLoad()

### Q22: How do you debug test failures?
**A:** 
- Log4j2 logs with detailed step information
- Screenshots captured automatically on failure
- Extent/Allure reports with failure stack traces
- Cucumber HTML reports with step-level pass/fail
- Console logging with thread names for parallel execution

## Advanced

### Q23: How do you handle dynamic elements?
**A:** Using dynamic XPath strategies in page objects, FluentWait with custom conditions, and JavaScriptUtils for stable element interaction when standard Selenium methods fail.

### Q24: How is the framework extensible?
**A:** 
- New browsers can be added by extending DriverFactory
- New keywords can be added in ActionEngine
- New utilities follow existing patterns
- Cucumber allows easy addition of feature files
- Maven dependencies are centralized in pom.xml
