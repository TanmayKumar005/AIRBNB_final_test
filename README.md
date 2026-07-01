# Airbnb UI Test Automation
## Selenium + Java + TestNG + Maven + Jenkins + ExtentReports

UI test automation suite for [Airbnb.com](https://www.airbnb.com) covering core public-facing flows. Fully integrated with Jenkins CI/CD pipeline for automated execution, reporting, and artifact archiving.

---

## Tech Stack

| Tool | Version | Purpose |
|---|---|---|
| Java | 17 | Language |
| Selenium WebDriver | 4.21.0 | Browser automation |
| TestNG | 7.10.2 | Test framework and assertions |
| Maven | 3.6+ | Build tool and dependency management |
| WebDriverManager | 5.8.0 | Automatic ChromeDriver binary management |
| ExtentReports | 5.1.1 | Rich HTML test execution reports |
| Jenkins | 2.x+ | CI/CD pipeline for automated test runs |

---

## Project Structure

```
airbnb-selenium-tests/
├── Jenkinsfile                          ← Jenkins declarative pipeline
├── pom.xml                              ← Maven dependencies and build config
├── testng.xml                           ← TestNG suite definition
├── README.md
└── src/test/
    ├── java/
    │   ├── pages/
    │   │   ├── HomePage.java            ← Home page locators and actions
    │   │   └── SearchResultsPage.java   ← Search results page locators and actions
    │   ├── utils/
    │   │   ├── ConfigReader.java        ← Reads config.properties at runtime
    │   │   ├── DriverManager.java       ← ThreadLocal WebDriver + screenshot capture
    │   │   ├── ExtentReportManager.java ← ExtentReports singleton
    │   │   └── WaitUtils.java           ← Centralized explicit waits
    │   ├── listeners/
    │   │   └── TestListener.java        ← TestNG listener — logs to ExtentReports
    │   └── tests/
    │       ├── BaseTest.java
    │       ├── TC01_HomePageLoadTest.java
    │       ├── TC02_LoginButtonVisibilityTest.java
    │       ├── TC03_LoginModalOpenTest.java
    │       ├── TC04_DestinationAutoSuggestTest.java
    │       ├── TC05_ValidDestinationSearchTest.java
    │       ├── TC06_GuestCounterIncrementTest.java
    │       ├── TC07_CategoryFiltersDisplayTest.java
    │       ├── TC08_ListingDetailNavigationTest.java
    │       ├── TC09_FooterLinksPresenceTest.java
    │       └── TC10_InvalidDestinationSearchTest.java
    └── resources/
        └── config.properties
```

---

## Test Cases

| ID | Test Case | Description |
|---|---|---|
| TC01 | Homepage Load | Logo visible, title contains 'Airbnb', domain is airbnb.com |
| TC02 | Login Button Visibility | Login/Signup button is visible and enabled on homepage |
| TC03 | Login Modal Opens | Clicking login button opens the auth dialog |
| TC04 | Destination Auto-Suggest | Typing a destination shows a suggestions dropdown |
| TC05 | Valid Destination Search | Valid city search returns listing cards and updates URL |
| TC06 | Guest Counter Increment | Incrementing adults updates the guests field value |
| TC07 | Category Filters Display | Category filter tabs are rendered and enabled |
| TC08 | Listing Detail Navigation | Clicking a listing card opens the detail page |
| TC09 | Footer Links Presence | Footer contains navigational links |
| TC10 | Invalid Destination Search | Gibberish input is handled gracefully with no crash |

---

## Local Setup

### Prerequisites
- Java 17+
- Maven 3.6+
- Google Chrome (latest)

### Run all tests
```bash
git clone https://github.com/<your-username>/airbnb-selenium-tests.git
cd airbnb-selenium-tests
mvn clean test
```

### Run a single test class
```bash
mvn clean test -Dtest=TC05_ValidDestinationSearchTest
```

### Run in headless mode
```bash
# Edit config.properties: headless=true
mvn clean test
```

### View test reports
After the run:
- **ExtentReport:** `reports/AirbnbTestReport.html`
- **TestNG built-in:** `target/surefire-reports/index.html`
- **Screenshots on failure:** `screenshots/`

---

## Jenkins Setup

### Required Jenkins Plugins
- **Maven Integration Plugin** — runs `mvn` commands in pipeline
- **TestNG Results Plugin** — parses and displays TestNG XML results
- **HTML Publisher Plugin** — publishes ExtentReports HTML to Jenkins UI
- **Email Extension Plugin** — sends pass/fail notifications
- **Pipeline Plugin** — runs the declarative `Jenkinsfile`

### Jenkins Tool Configuration
In **Manage Jenkins → Tools**, configure:
- JDK installation named `JDK-17`
- Maven installation named `Maven-3.9`

### Create Jenkins Pipeline Job
1. New Item → Pipeline
2. Under Pipeline, select **Pipeline script from SCM**
3. Set SCM to Git and point to this repository
4. Script Path: `Jenkinsfile`
5. Save and click **Build Now**

### Pipeline Stages

```
Checkout → Setup Config → Build → Run Tests → Publish TestNG Report
    → Publish ExtentReport → Archive Artifacts
```

| Stage | What it does |
|---|---|
| Checkout | Pulls latest code from SCM |
| Setup Config | Injects Jenkins build parameters into config.properties |
| Build | Compiles source and test classes via Maven |
| Run Tests | Executes TestNG suite — `mvn test` |
| Publish TestNG Report | Displays TestNG XML results in Jenkins UI |
| Publish ExtentReport | Publishes HTML report accessible from Jenkins build page |
| Archive Artifacts | Saves screenshots, reports, and surefire XMLs as build artifacts |

### Build Parameters (configurable per run)
| Parameter | Default | Description |
|---|---|---|
| `HEADLESS` | `true` | Run Chrome headless (set false for local debugging) |
| `APP_URL` | `https://www.airbnb.com/` | Target environment URL |

### Post-build Notifications
Jenkins sends email on build **SUCCESS** and **FAILURE** with build URL, report link, and console link.

---

## Design Notes

- **Page Object Model (POM):** locators and actions are isolated in `pages/` — test classes only call page methods, making locator changes a one-file fix
- **ThreadLocal WebDriver:** safe for parallel execution — enable `parallel="methods"` in `testng.xml` when ready
- **Config-driven:** URL, headless mode, and timeouts are in `config.properties` — Jenkins overrides them via the Setup Config stage
- **Listener-driven reporting:** `TestListener` auto-logs every test to ExtentReports without any report code inside test classes
- **Screenshot on failure:** `DriverManager.takeScreenshot()` is called from `TestListener.onTestFailure()` — no manual screenshot code needed per test

---

## Disclaimer

Built for educational purposes. Tests cover only public, unauthenticated flows on Airbnb's production site — no real bookings, accounts, or payments are involved.
