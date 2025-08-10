ARUNFRAMEWORK_SELENIUM
A Java + Selenium + TestNG + Cucumber + POM + Data-Driven automation framework with scalable design, browser flexibility, reporting, logging, and CI/CD readiness.

TECH STACK
Page Object Model (POM) for maintainability
Data-driven testing from Excel
Cucumber BDD for scenario-driven automation
Multi-browser support (Chrome, Firefox, Edge, etc.)
Log4j2 logging
HTML & JSON reporting via Cucumber & Extent Reports
Automatic screenshot capture for failed steps
Parallel test execution with TestNG
CI/CD ready (Jenkins, GitHub Actions, etc.)
Rerun failed tests support

RUN TESTS
Full suite: mvn clean test
Specific tag: mvn clean test -Dcucumber.filter.tags="@Smoke"
Rerun failed: mvn test -Dtest=runner.RerunFailedRunner

REPORTS
HTML: target/cucumber-reports.html
JSON: target/cucumber-reports/CucumberTestReport.json
Failed Scenarios: target/failedrerun.txt

CI/CD
Clone repo in Jenkins pipeline
Install Java & Maven on agent
Run mvn clean test
Archive reports & set build status as gatekeeper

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
