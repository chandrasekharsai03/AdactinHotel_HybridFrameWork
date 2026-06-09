# Adactin Hotel Hybrid Automation Framework

## Enterprise-Grade Test Automation Framework

A comprehensive Hybrid Automation Framework built for the Adactin Hotel Booking Application, combining Selenium WebDriver, Cucumber BDD, TestNG, Maven, and multiple design patterns.

## Framework Architecture

```
AdactinHotelFramework/
├── src/
│   ├── main/java/com/adactin/
│   │   ├── base/              # Base test class
│   │   ├── config/            # Configuration reader
│   │   ├── constants/         # Framework constants
│   │   ├── drivers/           # DriverFactory + ThreadLocal DriverManager
│   │   ├── enums/             # Enumerations (ExecutionMode, LocatorType)
│   │   ├── exceptions/        # Custom framework exceptions
│   │   ├── keywords/          # Keyword-Driven Engine (ActionEngine, KeywordExecutor)
│   │   ├── pages/             # Page Object Model classes (9 pages)
│   │   ├── reports/           # Extent Reports + Allure Reports managers
│   │   └── utils/             # Utilities (Excel, Wait, Screenshot, JS, Log)
│   └── test/
│       ├── java/com/adactin/
│       │   ├── runners/       # TestNG Cucumber Runners (Regression, Smoke, Sanity)
│       │   ├── stepdefinitions/ # Cucumber Step Definition classes
│       │   └── listeners/     # TestNG Listeners + RetryAnalyzer
│       └── resources/
│           ├── features/      # Cucumber Feature Files
│           ├── config/        # config.properties
│           └── testdata/      # Keyword Excel sheets
├── testdata/                  # Excel Test Data (LoginData.xlsx, HotelBookingData.xlsx)
├── screenshots/               # Failure screenshots
├── logs/                      # Log4j2 logs
├── extent-reports/            # Extent Reports output
├── allure-results/            # Allure Results
├── pom.xml                    # Maven build file
├── testng.xml                 # TestNG Regression Suite
├── testng-smoke.xml           # TestNG Smoke Suite
├── testng-sanity.xml          # TestNG Sanity Suite
├── Jenkinsfile                # Jenkins CI/CD pipeline
└── .github/workflows/maven.yml # GitHub Actions workflow
```

## Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 21 | Core programming language |
| Selenium WebDriver | 4.15.0 | Browser automation |
| TestNG | 7.8.0 | Test execution framework |
| Maven | 3.9+ | Build & dependency management |
| Cucumber BDD | 7.14.0 | Behavior-Driven Development |
| Apache POI | 5.2.4 | Excel data handling |
| Extent Reports | 5.1.1 | Rich HTML test reports |
| Allure Reports | 2.24.0 | Interactive test reports |
| Log4j2 | 2.21.0 | Logging framework |
| WebDriverManager | 5.6.2 | Automatic driver management |
| Jackson | 2.15.3 | Data serialization |

## Design Patterns

### 1. Page Object Model (POM)
- Each web page has a corresponding Page Class
- Encapsulates page elements and interactions
- Uses PageFactory for element initialization

### 2. Data-Driven Framework
- Test data stored in Excel files (LoginData.xlsx, HotelBookingData.xlsx)
- `ExcelUtils.java` reads data and provides to tests via DataProvider
- Enables testing with multiple data sets

### 3. Keyword-Driven Framework
- `ActionEngine.java` defines reusable keywords
- `KeywordExecutor.java` reads keywords from Excel and executes them
- Keywords: OpenBrowser, Navigate, EnterText, Click, SelectDropdown, etc.

### 4. Hybrid Framework
- Combines POM + Data-Driven + Keyword-Driven + Cucumber BDD
- Flexible architecture supporting multiple testing approaches

### 5. Singleton Pattern
- `ConfigReader` implements Singleton for configuration management
- `DriverManager` uses ThreadLocal for thread-safe WebDriver instances

### 6. Factory Pattern
- `DriverFactory` creates browser-specific WebDriver instances
- Supports Chrome, Firefox, Edge with both local and remote execution

### 7. ThreadLocal Driver
- `DriverManager` uses ThreadLocal<WebDriver> for parallel execution safety
- Each thread gets its own WebDriver instance

## Modules Automated

1. **Login** - Positive/Negative scenarios, field validations
2. **Registration** - New user registration, password/email validations
3. **Forgot Password** - Password reset flow, email validations
4. **Search Hotel** - Hotel search with filters, date validations
5. **Select Hotel** - Hotel selection, continue/cancel flow
6. **Book Hotel** - Booking with personal & payment details
7. **Booking Confirmation** - Order number validation
8. **Itinerary** - View/cancel bookings
9. **Logout** - Logout, session expiry validation

## Execution

### Prerequisites
- Java 21+
- Maven 3.9+
- Git

### Local Execution
```bash
# Run Regression Suite
mvn clean test -DsuiteXmlFile=testng.xml

# Run Smoke Suite
mvn clean test -DsuiteXmlFile=testng-smoke.xml

# Run Sanity Suite
mvn clean test -DsuiteXmlFile=testng-sanity.xml

# Run with specific browser
mvn clean test -Dbrowser=firefox

# Run with specific tags
mvn clean test -Dcucumber.filter.tags="@Smoke"

# Parallel execution
mvn clean test -DthreadCount=5
```

### Reporting
```bash
# Extent Reports (auto-generated)
# Located in: extent-reports/

# Allure Reports
mvn allure:report
# Located in: target/allure-report/

# Serve Allure Report locally
mvn allure:serve
```

### CI/CD

#### Jenkins
```bash
# Use Jenkinsfile in repository
pipeline {
    agent any
    stages {
        stage('Checkout')
        stage('Build')
        stage('Test')
        stage('Allure Report')
        stage('Archive')
    }
}
```

#### GitHub Actions
- `.github/workflows/maven.yml` defines CI/CD workflow
- Triggers on push/PR to main/develop
- Runs tests on Chrome, Firefox, Edge in parallel
- Generates and publishes Allure Reports to GitHub Pages

## Test Reports

### Extent Reports
- Dashboard with pass/fail/skip statistics
- Test execution timelines
- Screenshots on failure
- Environment information

### Allure Reports
- Interactive web interface
- Categories and severity levels
- Test steps and attachments
- Failure screenshots
- Environment info

## Framework Highlights

- **Cross-Browser**: Chrome, Firefox, Edge
- **Parallel Execution**: Multi-threaded test execution
- **Retry Mechanism**: Automatic retry for failed tests
- **Comprehensive Logging**: Log4j2 with console and file appenders
- **Centralized Configuration**: config.properties for all settings
- **Screenshots**: Automatic capture on failure
- **Extensible**: Easy to add new pages, features, and modules

## Project Structure Details

### Page Objects (9 Pages)
| Page Class | Corresponding Module |
|------------|---------------------|
| `LoginPage` | Login Functionality |
| `RegistrationPage` | User Registration |
| `ForgotPasswordPage` | Forgot Password |
| `SearchHotelPage` | Hotel Search |
| `SelectHotelPage` | Hotel Selection |
| `BookHotelPage` | Hotel Booking |
| `BookingConfirmationPage` | Booking Confirmation |
| `ItineraryPage` | Booked Itinerary |
| `LogoutPage` | Logout |

### Cucumber Features (7 Features)
| Feature File | Scenarios |
|-------------|-----------|
| `Login.feature` | 7 scenarios (1 positive, 6 negative) |
| `Registration.feature` | 5 scenarios |
| `SearchHotel.feature` | 5 scenarios |
| `SelectHotel.feature` | 3 scenarios |
| `BookHotel.feature` | 3 scenarios |
| `Itinerary.feature` | 4 scenarios |
| `Logout.feature` | 3 scenarios |

### Utilities
| Utility | Purpose |
|---------|---------|
| `ExcelUtils` | Excel read/write operations |
| `WaitUtils` | Explicit, Fluent, Implicit waits |
| `ScreenshotUtils` | Screenshot capture for reports |
| `JavaScriptUtils` | JavaScript execution helpers |
| `LogUtils` | Log4j2 wrapper |

## License
This project is for demonstration and educational purposes.
