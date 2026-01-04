Login Automation Testing | Playwright + Java + JUnit
📌 Project Summary

This project demonstrates end-to-end automation testing of a web application login module using Playwright with Java and JUnit 5.
It validates authentication workflows, UI error handling, and session management through functional and regression test cases.

The framework is designed with reliability, maintainability, and interview readiness in mind.

Application Under Test:
OrangeHRM Demo – https://opensource-demo.orangehrmlive.com/

🔍 Key Skills Demonstrated (ATS Keywords)

Test Automation (UI)

Functional Testing

Regression Testing

Test Case Design

Automation Framework Design

Playwright Automation

Java + JUnit 5

Assertions & Dynamic Waits

Locator Strategy

Test Lifecycle Management

Bug Reporting & Documentation

🧪 Test Coverage

The following real-world login scenarios are automated:

✔ Valid login with correct credentials

❌ Invalid login with incorrect password

🚫 Blank username validation

🚫 Blank password validation

🚫 Blank username & password validation

🔁 Logout flow validation

🔠 Username case-sensitivity behavior

These scenarios ensure positive, negative, and edge-case coverage.

🛠️ Technology Stack
Category	Tools
Programming Language	Java
Automation Tool	Playwright
Test Framework	JUnit 5
Build Tool	Maven
IDE	IntelliJ IDEA
OS	Cross-platform (Windows/Linux/macOS)
📂 Project Structure
login-automation/
│
├── src/test/java/
│   ├── BaseTest.java        # Browser & Playwright setup/teardown
│   └── LoginTests.java     # Login automation test cases
│
├── pom.xml                 # Maven dependencies
├── .gitignore              # Clean Git configuration
├── BugReport.md            # Sample bug report
├── TestCases.xlsx          # Manual test cases
└── README.md

🧩 Framework Design Highlights

Reusable BaseTest class

Centralized browser initialization

Clean teardown after each test

JUnit lifecycle annotations

@BeforeEach and @AfterEach

Robust locator strategy

Handles UI changes gracefully

Dynamic waits

Improves test stability

Failure screenshots

Automatic screenshot capture on test failure

▶️ How to Execute Tests
Prerequisites

Java 11+

Maven

Stable internet connection

Run Commands
mvn clean test

📸 Failure Handling

Screenshots are captured automatically when a test fails

Helps in debugging and defect analysis

Stored under the screenshots/ directory

📄 Documentation Artifacts

TestCases.xlsx

Manual test case design

Shows understanding of testing fundamentals

BugReport.md

Structured bug reporting format

Aligns with industry QA practices

🎯 Why This Project Matters (Recruiter View)

Demonstrates real automation skills, not toy examples

Covers functional + regression testing

Uses modern automation tooling (Playwright)

Shows QA + SDE mindset

Clean, production-like project structure

Ready to integrate into CI/CD pipelines

🚀 Planned Enhancements

Page Object Model (POM) implementation

Test reporting (Allure / Extent)

CI integration using GitHub Actions

Cross-browser execution

Environment configuration support

👤 Author

Lokesh Kumar Rongali
Automation Testing | Software Development | SDE Aspirant

🔑 Recruiter Tip

If you are reviewing this repository:

Start with LoginTests.java

Review assertions and locator strategy

Check test case coverage and structure
