# Enterprise Banking & Loan Management Automation Framework

## Framework Overview

This is an enterprise-grade automation testing framework built using **Java**, **Selenium WebDriver**, **TestNG**, **Maven**, **REST Assured**, and **Apache POI**. The framework validates critical banking regression workflows across both **UI and API layers** with a focus on stability, reusability, and comprehensive reporting.

---

## Project Structure

```
FinalAssessment/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/qentelli/FinalAssessment/
│   │   │       ├── base/
│   │   │       │   └── BaseTest.java              # Base test class with setup/teardown
│   │   │       ├── factory/
│   │   │       │   └── DriverFactory.java         # WebDriver factory (thread-safe)
│   │   │       ├── pages/
│   │   │       │   ├── LoginPage.java             # Login page object
│   │   │       │   ├── RegistrationPage.java      # Registration page object
│   │   │       │   ├── AccountServicePage.java    # Account operations page object
│   │   │       │   └── TransactionPage.java       # Transaction history page object
│   │   │       ├── api/
│   │   │       │   ├── BaseAPI.java               # Base API setup
│   │   │       │   ├── AuthAPI.java               # Authentication API
│   │   │       │   ├── UserAPI.java               # User creation API
│   │   │       │   └── FetchUserAPI.java          # User fetch API
│   │   │       ├── listeners/
│   │   │       │   └── TestListener.java          # TestNG listener for reporting
│   │   │       ├── reports/
│   │   │       │   └── ExtentManager.java         # Extent Reports manager
│   │   │       └── utils/
│   │   │           ├── ConfigReader.java          # Configuration reader
│   │   │           ├── CsvReader.java             # CSV data reader
│   │   │           ├── DynamicDataUtils.java      # Dynamic data generation
│   │   │           ├── ScreenshotUtils.java       # Screenshot capture utility
│   │   │           └── WaitUtils.java             # Explicit wait utilities
│   │   └── resources/
│   │       ├── config.properties                  # Configuration properties
│   │       ├── log4j2.xml                         # Logging configuration
│   │       └── testdata/
│   │           ├── loginData.csv                  # Login test data
│   │           ├── registrationData.csv           # Registration test data
│   │           ├── transferData.csv               # Transfer test data
│   │           └── apiData.csv                    # API test data
│   └── test/
│       └── java/
│           └── com/qentelli/FinalAssessment/
│               └── tests/
│                   ├── LoginTest.java             # Login test scenarios
│                   ├── RegistrationTest.java      # Registration test scenarios
│                   ├── AccountServiceTest.java    # Account operations tests
│                   ├── TransactionHistoryTest.java# Transaction history tests
│                   ├── NegativeTransferTest.java  # Negative test scenarios
│                   ├── ApiTest.java               # API test scenarios
│                   └── IntegrationTest.java       # UI + API integration tests
├── pom.xml                                        # Maven configuration
├── testng.xml                                     # TestNG execution configuration
├── logs/
│   └── automation.log                             # Execution logs
├── reports/
│   └── ExtentReport.html                          # Test execution report
└── screenshots/                                   # Test failure screenshots
```

---

## Key Features

### 1. **POM Architecture**
- Organized page object classes for each page
- Centralized element locators
- Reusable methods for common actions
- Separation of concerns

### 2. **Driver Factory Pattern**
- **ThreadLocal** for thread-safe driver management
- Config-driven browser selection (Chrome, Firefox, Edge)
- Automatic WebDriver setup via WebDriverManager
- Implicit and explicit wait configuration

### 3. **Data-Driven Testing**
- CSV-based test data management
- Support for multiple data sets
- Runtime dynamic data generation
- Config-driven parameters

### 4. **Wait Strategies**
- Explicit waits using WebDriverWait
- Element visibility wait
- URL contains wait
- Page text wait
- No hardcoded Thread.sleep() calls

### 5. **Reporting & Logging**
- Log4j2 for comprehensive logging
- Extent Reports for detailed HTML reports
- Automatic screenshot capture on test failure
- Runtime-generated data tracking
- Timestamp-based file naming

### 6. **API Testing**
- REST Assured for API automation
- Dynamic payload generation
- Response validation (status, schema, content)
- Token management for authentication
- Response time validation

### 7. **Listener Implementation**
- TestNG listeners for test lifecycle hooks
- Automatic screenshot capture on failure
- Report generation integration
- Test status logging

---

## Framework Dependencies

### Maven Dependencies

```xml
<!-- Selenium WebDriver -->
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.21.0</version>
</dependency>

<!-- TestNG -->
<dependency>
    <groupId>org.testng</groupId>
    <artifactId>testng</artifactId>
    <version>7.11.0</version>
</dependency>

<!-- WebDriverManager -->
<dependency>
    <groupId>io.github.bonigarcia</groupId>
    <artifactId>webdrivermanager</artifactId>
    <version>5.8.0</version>
</dependency>

<!-- REST Assured -->
<dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>rest-assured</artifactId>
    <version>5.5.0</version>
</dependency>

<!-- Apache POI -->
<dependency>
    <groupId>org.apache.poi</groupId>
    <artifactId>poi-ooxml</artifactId>
    <version>5.4.1</version>
</dependency>

<!-- Extent Reports -->
<dependency>
    <groupId>com.aventstack</groupId>
    <artifactId>extentreports</artifactId>
    <version>5.1.1</version>
</dependency>

<!-- Log4j -->
<dependency>
    <groupId>org.apache.logging.log4j</groupId>
    <artifactId>log4j-api</artifactId>
    <version>2.23.1</version>
</dependency>

<dependency>
    <groupId>org.apache.logging.log4j</groupId>
    <artifactId>log4j-core</artifactId>
    <version>2.23.1</version>
</dependency>
```

---

## Configuration

### config.properties

```properties
browser=chrome                                      # Browser type (chrome, firefox, edge)
baseURL=https://parabank.parasoft.com/parabank/index.htm  # Application base URL
implicitWait=10                                    # Implicit wait in seconds
explicitWait=20                                    # Explicit wait in seconds
```

### log4j2.xml

Configured to log to both console and file (`logs/automation.log`)

---

## Test Data Management

### CSV Files

All test data is externalized in CSV format:

**loginData.csv**
```
username,password
john,demo
wrongUser,wrongPassword
```

**registrationData.csv**
```
firstname,lastname,address,city,state,zipcode,phone,ssn
Nikki,Sai,Hyderabad Street,Hyderabad,Telangana,500001,9876543210,123456
Nikki,,Hyderabad Street,Hyderabad,Telangana,500001,9876543210,123456
```

**transferData.csv**
```
amount,description
100,Fund Transfer
500,Salary Transfer
```

---

## Test Execution

### Prerequisites
- Java 17+
- Maven 3.8+
- Chrome/Firefox/Edge browser
- Internet connection (for API endpoints and cloud test sites)

### Execution Steps

#### 1. **Local Execution**

**Run all tests:**
```bash
mvn clean test
```

**Run specific test class:**
```bash
mvn clean test -Dtest=LoginTest
```

**Run specific test method:**
```bash
mvn clean test -Dtest=LoginTest#validLoginTest
```

#### 2. **Parallel Execution**

Already configured in `testng.xml` with 5 threads:

```bash
mvn clean test
```

#### 3. **Jenkins Execution**

**Build command:**
```bash
mvn clean test
```

**Post-build actions:**
- Add Extent Reports plugin
- Publish test report HTML
- Archive logs and screenshots

---

## Test Scenarios

### I. UI Automation - Registration Workflow

**Test Class:** `RegistrationTest.java`

**Scenarios:**
1. **validRegistrationTest** - Register new customer with valid data
   - Navigate to registration page
   - Register with dynamic username/password
   - Validate successful registration
   - Verify welcome message

2. **negativeRegistrationTest** - Register without mandatory fields
   - Attempt registration with missing last name
   - Validate error message display
   - Verify application stability

### II. UI Automation - Account Services

**Test Classes:** `AccountServiceTest.java`, `TransactionHistoryTest.java`

**Scenarios:**
1. **transferFundsTest** - Complete fund transfer workflow
   - Login with valid credentials (from CSV)
   - Open new SAVINGS account
   - Validate account creation
   - Transfer funds with dynamic timestamp in description
   - Validate transfer completion

2. **accountCreationTest** - Create multiple account types
   - Login and open different account types
   - Validate account ID generation

3. **transferFundsTest (TransactionHistoryTest)** - Validate transaction history
   - Complete fund transfer
   - Navigate to transaction history
   - Validate transaction appears with correct amount
   - Verify timestamp in description

### III. Negative Test Scenarios

**Test Class:** `NegativeTransferTest.java`

**Scenarios:**
1. **invalidTransferAmountTest** - Transfer with invalid amount
   - Attempt transfer with empty amount
   - Validate error handling
   - Verify application stability

2. **transferWithoutDestinationAccountTest** - Transfer without destination
   - Attempt transfer without selecting destination
   - Validate error or rejection

### IV. API Automation

**Test Class:** `ApiTest.java`

**Scenarios:**
1. **loginApiTest** - Authentication API
   - POST /api/login
   - Validate status code 200
   - Validate token generation
   - Validate response structure
   - Validate response time < 3 seconds

2. **createUserTest** - Create user API
   - POST /api/users with dynamic payload
   - Generate runtime username
   - Validate status code 201
   - Validate user ID generation
   - Store user ID dynamically

3. **fetchUserTest** - Fetch user details
   - GET /api/users/{userId} using dynamic ID
   - Validate response consistency
   - Validate response schema
   - Validate response time < 3 seconds

### V. Integration Testing

**Test Class:** `IntegrationTest.java`

**Scenario:** uiApiIntegrationTest
- Execute Create User API
- Generate runtime username dynamically
- Validate API response
- Print user ID to console, logs, and report
- Validate runtime data tracking

---

## Dynamic Data Handling

### Runtime Data Generation

**Username Generation:**
```java
String dynamicUsername = "nikki" + (int)(Math.random() * 10000);
```

**Password Generation:**
```java
String dynamicPassword = DynamicDataUtils.getDynamicPassword();
```

**Timestamp Generation:**
```java
String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
String descriptionWithTimestamp = transferDescription + "_" + timestamp;
```

### Data Logging

All dynamic data is logged to:
- Console (System.out.println)
- Log file (logs/automation.log)
- Test report (Extent Reports HTML)

---

## Locator Strategy

### Best Practices Used
- ✅ Relative XPath: `//input[@value='Log In']`
- ✅ CSS Selectors: `h1.title`
- ✅ ID locators: `#customer.username`
- ✅ LinkText: `Link.text("Register")`
- ✅ Name attribute: `[name="username"]`

### Avoided
- ❌ Absolute XPath
- ❌ Dynamic/fragile locators
- ❌ Hardcoded wait times

---

## Exception Handling

### Try-Catch Blocks
- API request failures
- Element visibility timeouts
- Navigation errors
- File read failures

### Logging
- All exceptions logged with timestamps
- Stack traces captured
- Test continues on specific exceptions

---

## Parallel Execution

### Configuration (testng.xml)

```xml
<suite name="Suite" thread-count="5">
    <test name="Test">
        <classes>
            <class name="com.qentelli.FinalAssessment.tests.RegistrationTest"/>
            <class name="com.qentelli.FinalAssessment.tests.LoginTest"/>
            <class name="com.qentelli.FinalAssessment.tests.AccountServiceTest"/>
            <!-- Additional test classes -->
        </classes>
    </test>
</suite>
```

### Thread Safety
- ThreadLocal WebDriver management
- Independent test data sets
- No shared state between threads
- Proper driver cleanup in @AfterMethod

---

## Reporting & Artifacts

### Extent Reports

Generated at: `reports/ExtentReport.html`

Contains:
- Test execution summary
- Pass/Fail statistics
- Execution timeline
- Screenshot attachments
- Test logs
- Runtime-generated data

### Logs

Generated at: `logs/automation.log`

Captures:
- Browser launch
- Registration/Login execution
- Account creation execution
- Fund transfer execution
- API execution
- Parallel execution flow
- Failures and exceptions
- Screenshot paths
- Runtime-generated data

### Screenshots

Location: `screenshots/`

Format: `{TestName}_{Date}_{Time}.png`

Example: `transferFundsTest_20260525_125416.png`

---

## Framework Consistency & Quality

### Code Standards
- Consistent naming conventions
- PascalCase for class names
- camelCase for methods and variables
- Clear method documentation
- Reusable utility methods
- No code duplication

### Best Practices
- No Thread.sleep() calls
- Explicit waits only
- Config-driven execution
- Data externalization
- Listener-based reporting
- Proper exception handling

### Validations
- All assertions have meaningful messages
- Status code validations
- Response structure validation
- URL/page element presence validation
- Data consistency validation
- Response time validation

---

## Assumptions

1. **Test Environment**
   - ParaBank application is accessible at: https://parabank.parasoft.com/parabank/index.htm
   - ReqRes API is accessible at: https://reqres.in/api
   - Stable internet connection available

2. **Test Data**
   - CSV files contain valid test data in expected format
   - Test account exists for login tests (john/demo)
   - Database is reset/consistent for account operations

3. **Browser**
   - Chrome/Firefox/Edge browser installed on execution machine
   - WebDriver Manager automatically downloads compatible drivers

4. **Execution**
   - Tests execute sequentially within each class
   - Each test has 10-second implicit wait
   - 20-second explicit wait for specific elements

---

## Challenges Faced

### 1. **Dynamic Element Identification**
- **Challenge:** Transaction history locators vary across page loads
- **Solution:** Used flexible XPath with contains() function

### 2. **API Response Consistency**
- **Challenge:** ReqRes API returns sequential IDs, hard to match UI data
- **Solution:** Store user ID dynamically and pass to Fetch User API

### 3. **Timestamp Synchronization**
- **Challenge:** Need to track transfers across multiple pages
- **Solution:** Append timestamp to transfer description for traceability

### 4. **Parallel Execution**
- **Challenge:** Driver state sharing between threads
- **Solution:** Implemented ThreadLocal<WebDriver> in DriverFactory

### 5. **Config-Driven Execution**
- **Challenge:** Hardcoded URLs and wait times scattered across code
- **Solution:** Created ConfigReader to read from config.properties

### 6. **Test Data Management**
- **Challenge:** Hardcoded credentials reduces code reusability
- **Solution:** Implemented CsvReader for externalized data

---

## Future Enhancements

1. **Database Integration**
   - Direct database validation for transaction records
   - Account balance verification from database

2. **Cross-Browser Testing**
   - Parameterized tests for multiple browsers
   - Browser-specific handling

3. **Mobile Testing**
   - Appium integration for mobile automation
   - Responsive design testing

4. **Performance Testing**
   - Load testing integration
   - Response time trend analysis

5. **Advanced Reporting**
   - Email reporting with Extent Reports
   - Slack/Teams notifications
   - Dashboard integration

6. **CI/CD Pipeline**
   - Jenkins job configuration
   - GitHub Actions integration
   - Scheduled test runs

---

## Troubleshooting

### Issue: WebDriver Not Found
**Solution:** Update WebDriverManager
```bash
mvn clean compile
```

### Issue: CSV File Not Found
**Solution:** Verify file path in test class
```java
// Use absolute path or adjust relative path from project root
String[] data = CsvReader.getTestData("src/main/resources/testdata/loginData.csv", 1);
```

### Issue: Timeout on Element Wait
**Solution:** Increase explicit wait in WaitUtils
```java
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
```

### Issue: Tests Failing in Parallel
**Solution:** Verify ThreadLocal implementation and ensure proper driver cleanup:
```java
DriverFactory.quitBrowser();  // Must be called in @AfterMethod
```

---

## Contact & Support

For framework issues, enhancements, or questions:
- Review logs in: `logs/automation.log`
- Check reports in: `reports/ExtentReport.html`
- Verify test data in: `src/main/resources/testdata/`

---

## Version Information

- **Framework Version:** 1.0
- **Java Version:** 17+
- **Maven Version:** 3.8+
- **Selenium Version:** 4.21.0
- **TestNG Version:** 7.11.0
- **Extent Reports Version:** 5.1.1
- **Log4j Version:** 2.23.1
- **Created:** May 25, 2026

---

## Conclusion

This framework demonstrates enterprise-level automation practices with:
✅ Strong architecture and design patterns
✅ Comprehensive test coverage
✅ Robust error handling
✅ Detailed reporting and logging
✅ Data-driven approach
✅ Configuration management
✅ Thread-safe parallel execution
✅ API + UI integration testing

The framework is production-ready and scalable for future enhancements.
