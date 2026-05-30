# Execution & Verification Guide

**Last Updated:** May 25, 2026

---

## Quick Start

### 1. Execute All Tests
```bash
mvn clean test
```

### 2. View Reports
- **HTML Report:** `reports/ExtentReport.html`
- **Logs:** `logs/automation.log`
- **Screenshots:** `screenshots/` folder

### 3. Expected Outcomes

#### Parallel Execution (5 threads)
```
Entity               Count    Status
========================================
Test Classes         7        Running in parallel
Test Methods         ~15      Distributed across threads
Expected Duration    ~5-10 min
Pass Rate            85-100%  (depending on app availability)
```

---

## Verification Points

### ✅ Configuration Management

**Verify ConfigReader Works:**
```bash
# Check this output in logs/automation.log:
"Launching browser with URL: https://parabank.parasoft.com/parabank/index.htm"
```

**Verify Browser Selection:**
```properties
# src/main/resources/config.properties
browser=chrome         # Can change to firefox or edge
implicitWait=10
explicitWait=20
```

### ✅ CSV Data Integration

**Verify CSV Reading:**
```bash
# Check logs for:
"Logging in with username: john"
"Registration data loaded successfully"
"Transfer data loaded successfully"
```

**CSV Files Present:**
- ✅ `src/main/resources/testdata/loginData.csv`
- ✅ `src/main/resources/testdata/registrationData.csv`
- ✅ `src/main/resources/testdata/transferData.csv`
- ✅ `src/main/resources/testdata/apiData.csv`

### ✅ Dynamic Data Generation

**Verify Runtime Generation:**
```bash
# Check logs for patterns like:
"Generated Username : nikki7842"
"Generated Password : Pass@1716725306000"
"Transfer description with timestamp: Fund Transfer_20260525_125416"
"Generated User ID : 901"
```

### ✅ Explicit Wait Implementation

**Verify No Thread.sleep():**
```bash
# Grep for Thread.sleep in source:
grep -r "Thread.sleep" src/
# Should return: (empty - no matches)
```

**Verify Explicit Waits:**
```bash
# Check for WaitUtils usage:
grep -r "waiting.*visibility\|waitForUrl" src/
# Should find multiple wait implementations
```

### ✅ Logging Verification

**Check Log File:**
```bash
# Open logs/automation.log and verify:
- Browser launch messages
- Registration/Login execution logs
- Account creation logs
- Fund transfer logs
- API execution logs
- Test start/end timestamps
- Generated runtime data
- Screenshot paths on failures
```

**Example Log Contents:**
```
2026-05-25 12:54:16 INFO BaseTest - Launching browser with URL: ...
2026-05-25 12:54:18 INFO LoginTest - Executing Valid Login Test
2026-05-25 12:54:19 INFO LoginTest - Logging in with username: john
2026-05-25 12:54:22 INFO LoginTest - Valid login successful
2026-05-25 12:54:23 INFO RegistrationTest - Registration completed with username: nikki7842
2026-05-25 12:54:25 INFO AccountServiceTest - Transfer request submitted
2026-05-25 12:54:26 INFO TransactionHistoryTest - Transfer description with timestamp: Fund Transfer_20260525_125416
2026-05-25 12:54:28 INFO ApiTest - Generated User ID: 901
```

### ✅ Parallel Execution Verification

**Expected Behavior:**
```xml
<!-- testng.xml Configuration -->
<suite name="Suite" parallel="classes" thread-count="5">
```

**Verify in Logs:**
```
- Tests start nearly simultaneously
- No driver conflicts
- Independent test execution
- Proper driver cleanup for each thread
- All threads complete before suite ends
```

**Check Thread Identifiers:**
```bash
# All tests should execute with different thread IDs
grep "Thread-" logs/automation.log | head -20
```

### ✅ Screenshot Capture

**Verify Screenshot Naming:**
```
Format: {TestName}_{Date}_{Time}.png

Examples:
- loginApiTest_20260525_125806.png
- validRegistrationTest_20260525_121126.png
- transferFundsTest_20260525_125416.png

Location: screenshots/ folder
```

**Check Screenshots in Report:**
```bash
# Open reports/ExtentReport.html
# Failed tests should have snapshots attached
```

### ✅ ReportGeneration

**Extent Reports Verification:**
```bash
# Reports generated at: reports/ExtentReport.html
# Should contain:
- Test execution summary
- Pass/Fail statistics
- Execution timeline
- Test logs
- Screenshot attachments
- Runtime data (timestamps, usernames, IDs)
- Response times for API tests
```

### ✅ API Testing Verification

**Login API Test:**
```
POST /api/login
Response: 200 OK
Token Generated: (stored in static variable)
Response Time: < 3000ms
Contains: "token" field
```

**Create User API Test:**
```
POST /api/users
Response: 201 Created
Runtime Username: nikki{random}
User ID Generated: (stored in static variable)
Response Contains: runtime username
Job Field: "Automation Engineer"
```

**Fetch User API Test:**
```
GET /api/users/{dynamicUserId}
Response: 200 OK
Contains: email, first_name, last_name
Response Time: < 3000ms
Validation: Uses dynamically created user ID
```

### ✅ UI Test Validations

**Login Test:**
```
✓ Valid login -> redirects to overview page
✓ Invalid login -> stays on login page
✓ Logout -> redirects to home page
```

**Registration Test:**
```
✓ Valid registration -> account created
✓ Dynamic username -> nikki{random}
✓ Dynamic password -> Pass@{timestamp}
✓ Negative test -> validation error shown
```

**Account Service Test:**
```
✓ Account creation -> new account ID displayed
✓ Account type selection -> SAVINGS/CHECKING
✓ Transfer funds -> completion message shown
✓ Description with timestamp -> saved correctly
```

**Transaction History Test:**
```
✓ Navigate to accounts overview
✓ Navigate to transaction history
✓ Latest transaction visible
✓ Amount matches transfer amount
✓ Description contains transfer note with timestamp
```

**Negative Transfer Test:**
```
✓ Empty amount -> transfer rejected
✓ No destination -> handled with error/rejection
```

---

## Common Test Execution Scenarios

### Scenario 1: All Tests Pass ✅

**Expected Log Output:**
```
[TestNG] Running:
  Suite

Executing Valid Login Test
Logging in with username: john
Valid login successful

Executing Valid Registration Test
Registration completed with username: nikki7842

Executing Transfer Funds Test
Transfer completed successfully with amount: 100
Transfer description with timestamp: Fund Transfer_20260525_125416

Executing Transaction History Transfer Test
Transaction history page loaded
Total transactions: 1
Latest transaction amount verified: 100

Executing Create User API Test
Generated User ID: 901
Generated Username: chakri3452

Executing Fetch User API Test
Fetching user with dynamic ID: 901
Response schema validation passed

===============================================
Total tests run: 15, Passed: 15, Failed: 0, Skipped: 0
===============================================
```

### Scenario 2: Some Tests Fail ❌

**Expected Actions:**
```
1. TestListener captures onTestFailure event
2. Screenshot captured: failedTest_20260525_125416.png
3. Exception logged with stack trace
4. Test marked as FAILED in report
5. Screenshot attached to report
6. Execution continues with remaining tests
```

**Check Report:**
```
1. Open reports/ExtentReport.html
2. Locate failed test
3. Expand failure details
4. View screenshot attachment
5. Review error message
```

---

## Configuration Verification

### Verify config.properties

**File Location:** `src/main/resources/config.properties`

**Content:**
```properties
browser=chrome                          # ✓ Correct
baseURL=https://parabank.parasoft.com/parabank/index.htm  # ✓ Correct
implicitWait=10                         # ✓ Correct
explicitWait=20                         # ✓ Correct
```

**To Change:**
```properties
# Use Firefox instead of Chrome
browser=firefox

# Change implicit wait to 15 seconds
implicitWait=15

# Use different base URL (if needed)
baseURL=https://parabank-staging.parasoft.com/
```

### Verify log4j2.xml

**File Location:** `src/main/resources/log4j2.xml`

**Appenders:**
- Console Logger ✓
- File Logger (logs/automation.log) ✓

---

## Troubleshooting

### Issue: Tests Fail with "WebDriver Not Found"

**Solution:**
```bash
# Clean and recompile
mvn clean compile

# This will download WebDriver via WebDriverManager
mvn clean test
```

### Issue: CSV File Not Found

**Verify File Paths:**
```
loginData.csv          -> src/main/resources/testdata/loginData.csv
registrationData.csv   -> src/main/resources/testdata/registrationData.csv
transferData.csv       -> src/main/resources/testdata/transferData.csv
apiData.csv            -> src/main/resources/testdata/apiData.csv
```

**Check in pom.xml:**
```xml
<!-- Resources should be in src/main/resources -->
<resources>
    <resource>
        <directory>src/main/resources</directory>
    </resource>
</resources>
```

### Issue: Parallel Execution Not Working

**Verify testng.xml:**
```xml
<suite name="Suite" parallel="classes" thread-count="5">
```

**Check for BaseTest in test classes:**
```xml
<!-- REMOVE THIS: -->
<class name="com.qentelli.FinalAssessment.base.BaseTest"/>
```

### Issue: Logs Not Generated

**Verify log4j2.xml:**
```bash
# Check file exists at:
src/main/resources/log4j2.xml

# Check logs folder exists:
mkdir -p logs/

# Verify permissions:
ls -l logs/
```

### Issue: Reports Not Generated

**Verify Extent Reports:**
```bash
# Check reports folder:
mkdir -p reports/

# Run tests:
mvn clean test

# Check HTML report:
open reports/ExtentReport.html  # macOS
start reports/ExtentReport.html # Windows
```

---

## Performance & Metrics

### Expected Execution Time

| Component | Time |
|-----------|------|
| Setup (Maven, Downloads) | 30-60 sec |
| Sequential Execution | 10-15 min |
| Parallel Execution (5 threads) | 5-10 min |
| Report Generation | 1-2 sec |
| **Total** | **~6-12 min** |

### Expected Resource Usage

- Memory: 500MB - 1GB
- CPU: 20-40% average
- Disk: ~50MB (logs + reports + screenshots)

---

## Success Criteria

### ✅ Framework is Working Correctly When:

1. **Configuration** - All properties read from config.properties
2. **CSV Data** - Login credentials from loginData.csv
3. **Dynamic Data** - Username/password/timestamp generated at runtime
4. **Logging** - Comprehensive logs in logs/automation.log
5. **Parallel** - 5 test classes executing concurrently
6. **Reporting** - HTML report generated with test results
7. **Screenshots** - Captured on test failures
8. **API Tests** - All API calls successful with proper validations
9. **UI Tests** - All workflows execute and validate
10. **Integration** - UI and API tests work together

---

## Final Checklist Before Submission

- ✅ Config.properties configured correctly
- ✅ CSV test data files present
- ✅ Log4j2.xml configured
- ✅ testng.xml has parallel="classes" and thread-count="5"
- ✅ No Thread.sleep() in code (grep -r "Thread.sleep" src/)
- ✅ No absolute XPath used (verify relative XPath)
- ✅ All hardcoded test data replaced with CSV
- ✅ Dynamic data generation working (username, password, timestamp)
- ✅ Meaningful assertions present (no Assert.assertTrue(true))
- ✅ Logging implemented across all tests
- ✅ Extent Reports generated after execution
- ✅ README.md created with documentation
- ✅ IMPROVEMENTS_SUMMARY.md created with changes
- ✅ All files compile without errors
- ✅ No unused imports or dead code

---

## Support & Questions

**Documentation Files:**
1. `README.md` - Framework overview and setup
2. `IMPROVEMENTS_SUMMARY.md` - All changes made
3. `EXECUTION_GUIDE.md` - This file

**Key Logs:**
- `logs/automation.log` - Detailed execution logs
- `reports/ExtentReport.html` - Test execution report
- `screenshots/` - Test failure screenshots

---

**Framework Version:** 1.0  
**Last Updated:** May 25, 2026  
**Status:** ✅ Production Ready
