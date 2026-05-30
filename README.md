# 🏦 Banking Automation Framework

A robust, enterprise-grade test automation framework designed for validating critical banking applications and workflows. Built using a modular architecture, this project utilizes **Java**, **Maven**, and **TestNG** to ensure comprehensive test coverage, robust assertion handling, and detailed execution reporting.



## 🛠️ Tech Stack & Dependencies

* **Language:** Java (JDK 17+)
* **Build Management:** Apache Maven
* **Testing Framework:** TestNG
* **Design Pattern:** Page Object Model (POM) / Component-Driven Architecture
* **Reporting:** Built-in TestNG HTML Reports / Extent Reports integration


## 📂 Project Architecture & Key Directories

Based on the repository layout, the project structure is organized as follows:

* **`src/`** - Contains core automated scripts, page objects, step definitions, and utility classes.
* **`testng.xml`** - The central test suite configuration file managing execution order, parallel test running, and parameterization.
* **`pom.xml`** - Maven configuration file housing all core dependencies (Selenium, TestNG, Apache POI, etc.) and build plugins.
* **`reports/` & `test-output/`** - Automated target directories where test execution logs, charts, and detailed HTML reports are compiled.
* **`screenshots/`** - Automated capture directory designed to log failure states during regression execution.



## 📝 Compliance & Execution Documentation

This framework includes comprehensive documentation detailing the quality assurance lifecycle, located within the `FinalAssessment` workspace:

* **`EXECUTION_GUIDE.md`** - Step-by-step documentation on setting up, configuring, and executing the automation suite.
* **`REQUIREMENTS_VERIFICATION.md`** - Mapping matrix verifying that every automated test aligns with business requirements.
* **`FIXES_APPLIED.md` & `IMPROVEMENTS_SUMMARY.md`** - Historic log tracking applied architectural code fixes and optimization updates.
* **`COMPLETION_REPORT.md`** - Final evaluation summary showcasing passing rates, stability metrics, and framework readiness.



## 🚀 How to Execute the Automation Suite

Ensure you have **Java JDK** and **Apache Maven** installed and configured in your system environment variables before proceeding.

### Execution via Command Line (Maven)
Navigate to the root directory containing the `pom.xml` file and run:
```bash
# Clean the project target folder and run all tests defined in pom.xml
mvn clean test


📊 Viewing Test Reports
After a test execution cycle concludes, navigate to the generated artifact directories to review results:

Open the FinalAssessment/reports/ or test-output/ directory.

Open index.html or the primary report file directly in any modern browser to view pass/fail statistics, execution timing, and failure stack traces.
