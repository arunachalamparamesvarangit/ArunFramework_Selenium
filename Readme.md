# ARUNFRAMEWORK_SELENIUM

A **Java + Selenium + TestNG + Cucumber + POM + Data-Driven** automation framework with scalable design, browser flexibility, rich reporting, logging, and CI/CD readiness.

---

## 🚀 Tech Stack

- **Page Object Model (POM)** for maintainability
- **Data-Driven Testing** from Excel
- **Cucumber BDD** for scenario-driven automation
- **Multi-Browser Support**: Chrome, Firefox, Edge, etc.
- **Log4j2 Logging**
- **HTML & JSON Reporting** via Cucumber & Extent Reports
- **Automatic Screenshot Capture** for failed steps
- **Parallel Test Execution** with TestNG
- **CI/CD Ready**: Jenkins, GitHub Actions, etc.
- **Rerun Failed Tests** support

---

## 🏃‍♂️ Run Tests

| Command | Description |
|---------|-------------|
| `mvn clean test` | Run full suite |
| `mvn clean test -Dcucumber.filter.tags="@Smoke"` | Run specific tag |
| `mvn test -Dtest=runner.RerunFailedRunner` | Rerun failed tests |

---

## 📊 Reports

| Report Type | Location |
|-------------|----------|
| HTML | `target/cucumber-reports.html` |
| JSON | `target/cucumber-reports/CucumberTestReport.json` |
| Failed Scenarios | `target/failedrerun.txt` |

---

## 🔄 CI/CD Integration

1. **Clone repo** in Jenkins pipeline
2. **Install Java & Maven** on the agent
3. **Run tests** using:
   ```bash
   mvn clean test


ArunFramework_Selenium/
│
├── 📦 src/
│   ├── main/
│   │   └── java/
│   │       ├── config/
│   │       │   └── ConfigReader.java
│   │       │
│   │       ├── factory/
│   │       │   ├── DriverFactory.java
│   │       │   └── DriverManager.java
│   │       │
│   │       ├── pages/
│   │       │   ├── HomePage.java
│   │       │   └── LoginPage.java
│   │       │
│   │       └── utils/
│   │           ├── ExcelUtils.java
│   │           ├── ScreenshotUtils.java
│   │           └── WaitUtils.java
│   │
│   └── resources/
│       └── config/
│           └── config.properties
│
├── test/
│   ├── java/
│   │   ├── hooks/
│   │   │   └── Hooks.java
│   │   │
│   │   ├── runner/
│   │   │   ├── TestRunner.java
│   │   │   └── RerunFailedRunner.java
│   │   │
│   │   └── stepdefinition/
│   │       └── LoginSteps.java
│   │
│   └── resources/
│       ├── feature/
│       │   └── sample.feature
│       │
│       └── config/
│           └── testdata.xlsx
│
├── pom.xml
├── README.txt
└── target/   # Test output and reports
