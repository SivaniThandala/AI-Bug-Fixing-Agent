# AI-Assisted Bug Fixing Agent

## Project Overview

The **AI-Assisted Bug Fixing Agent** is a Java-based prototype that demonstrates how software bug management, source-code investigation, controlled code modification, and automated QA testing can be integrated into a single application.

The system provides an interactive Java Swing dashboard through which users can manage bug reports, analyse issues, identify possible root causes, generate fix recommendations, prepare code-change proposals, and perform automated verification.

The project also includes an E-Commerce Bug-Fixing Agent and Jira integration. It can retrieve Jira issues, investigate reported bugs, inspect affected Java source files, apply predefined fixes for supported bug patterns, perform code reviews, execute regression tests, and display QA readiness results.

The goal is to demonstrate how automation can reduce manual effort in software debugging and testing workflows.

## Technologies Used

- Java (JDK 17)
- Java Swing
- Object-Oriented Programming (OOP)
- Java Collections (ArrayList)
- File Handling
- Java NIO
- Java ProcessBuilder
- Exception Handling
- Jira REST API
- Git and GitHub
- Visual Studio Code

## Key Features

1. **Bug Management:** Load and manage sample bug reports using a local bug queue.
2. **Bug Analysis:** Analyse bug descriptions and identify possible root causes using rule-based logic.
3. **Priority Detection:** Classify bugs into HIGH, MEDIUM, or LOW priority.
4. **Fix Suggestions:** Generate suggested solutions based on identified bug patterns.
5. **Code Fix Agent:** Analyse bug details and reproduction steps to identify potentially affected application areas.
6. **Fix Proposal Generation:** Generate structured code-change proposals for developer review.
7. **Controlled Source-Code Modification:** Apply predefined fixes to supported Java source-code patterns.
8. **Source Backup:** Create backups before modifying source files.
9. **Automated Compilation:** Compile modified Java applications programmatically.
10. **Automated Execution:** Execute Java applications using ProcessBuilder.
11. **Automated Verification:** Capture application output and compare it with expected results.
12. **Internal QA Testing:** Execute five validation checks for the main bug-processing workflow.
13. **Jira Integration:** Retrieve and process Jira bug tickets using the Jira REST API.
14. **E-Commerce Bug Investigation:** Investigate reported e-commerce bugs and inspect affected Java source code.
15. **Predefined Bug Fixes:** Apply supported fixes for cart total calculation and out-of-stock validation.
16. **Code Review:** Verify whether expected source-code changes have been applied.
17. **Regression Testing:** Execute project-defined tests to validate application behaviour.
18. **Bug History:** Maintain records of processed bugs and QA results.
19. **Jira Status Handling:** Check issue statuses and report whether manual review is required before a status transition.
20. **QA Readiness Check:** Approve or block simulated QA readiness based on code review and regression test results.
21. **Interactive Dashboard:** Access the different project features through a Java Swing interface.

## Dashboard Controls
_______________________________________________________________________________________________________________________
| Dashboard Button          |                     Function                                                            | 
|_____________________________________________________________________________________________________________________|
| Analyze Bug               | Analyses the selected bug                                                               |
| Generate Fix              | Generates a suggested fix                                                               |
| Run QA Tests              | Executes internal QA checks                                                             |
| Save Bug Report           | Saves the bug report                                                                    |
| QA Deploy                 | Performs a simulated deployment-readiness check                                         |
| Clear                     | Clears dashboard fields                                                                 |
| Load Next Bug             | Loads the next bug from the queue                                                       |
| Prepare Code Patch        | Prepares a source-code fix proposal                                                     |
| Apply Sample Fix          | Applies the predefined login fix                                                        |
| Verify Fixed Code         | Compiles and verifies the modified login application                                    |
| E-Commerce Agent          | Runs e-commerce bug investigation, supported fixes, code review, and regression testing |
| Fetch Jira Bugs           | Retrieves and processes Jira issues                                                     |
|_____________________________________________________________________________________________________________________|

## Project Structure

```text
AI-Bug-Fixing-Agent/
│
├── src/
│   ├── Main.java
│   ├── Bug.java
│   ├── BugAnalyzer.java
│   ├── FixGenerator.java
│   ├── TestRunner.java
│   ├── CodeFixAgent.java
│   ├── Dashboard.java
│   ├── BugQueue.java
│   ├── BugTicket.java
│   ├── BugTicketReader.java
│   ├── BugInvestigationAgent.java
│   ├── BugFixGenerator.java
│   ├── BugFixTest.java
│   ├── CodeReviewAgent.java
│   └── EcommerceRegressionTest.java
│
├── sample-app/
│   ├── src/
│   │   ├── LoginApp.java
│   │   └── LoginApp.java.bak
│   │
│   └── ecommerce-app/
│       ├── src/
│       │   ├── Product.java
│       │   ├── ProductService.java
│       │   ├── Cart.java
│       │   ├── Cart.java.bak
│       │   ├── Order.java
│       │   ├── CheckoutService.java
│       │   └── EcommerceApp.java
│       │
│       ├── web/
│       ├── tests/
│       └── out/
│
├── bug-reports/
│   ├── BUG-101-proposed-fix.txt
│   ├── BUG-109.txt
│   ├── BUG-110.txt
│   └── ...
│
├── out/
└── README.md
```

*Note: The structure above represents the main project components. Generated reports, backups, and compiled files may vary depending on execution.*

## How to Run the Project

### Prerequisites

- Java JDK 17 or above
- Visual Studio Code or another Java-supported IDE
- Java compiler (`javac`) available in the system PATH
- Internet connection and Jira API credentials for Jira integration

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Open the Project Directory

```bash
cd AI-Bug-Fixing-Agent
```

### Step 3: Compile the Project

Open a terminal in the main project directory and execute:

```cmd
javac -d out src\*.java sample-app\ecommerce-app\src\*.java
```

### Step 4: Run the Application

```cmd
java -cp out Main
```

The Java Swing dashboard will open. Select the required feature to begin.

## Jira Integration

The project integrates with Jira to retrieve and process bug issues.

### Features

- Connects to Jira using the REST API.
- Retrieves configured Jira issue IDs.
- Reads bug details such as issue ID, title, priority, status, and description.
- Processes retrieved issues through the investigation workflow.
- Displays investigation results in the dashboard.
- Checks Jira issue statuses and reports whether further review is required.

### Jira Configuration

The application reads Jira credentials from environment variables instead of requiring API tokens to be written directly into the source code.

Configure these variables in PowerShell before running the application:

```powershell
$env:ATLASSIAN_EMAIL = "your-jira-email"
$env:ATLASSIAN_API_TOKEN = "your-jira-api-token"
```

Use your own Jira account details and API token. Never commit actual credentials or API tokens to GitHub.

**Security:** Keep API tokens private. Do not include them in source files, screenshots, README examples, or public repositories.

## Main Bug Processing Workflow

The main Bug Fixing Agent follows these stages:

1. Load a bug report from the local bug queue.
2. Validate the bug details.
3. Analyse the bug description.
4. Identify possible root causes.
5. Determine the priority level.
6. Generate suggested fixes.
7. Prepare a structured code-change proposal.
8. Run internal QA checks.
9. Save the bug report and processing history.

## Code Fix Agent

The Code Fix Agent analyses bug details and prepares proposed source-code changes.

### Features

- Reads bug titles, descriptions, and reproduction steps.
- Identifies potentially affected application areas.
- Generates proposed code changes based on supported patterns.
- Creates structured fix proposals.
- Saves proposals in the `bug-reports` directory.
- Indicates when developer review is required.

## Controlled Source-Code Modification

The project includes a controlled source-code modification feature using a sample Java login application.

### Workflow

1. A sample Java application contains a predefined login validation issue.
2. The agent checks the source file for a specific known incorrect condition.
3. It creates a backup of the original source file.
4. It replaces the supported incorrect condition.
5. It saves the modified Java source file.
6. The modified application is compiled and verified.

### Example

Original condition:

```java
password.equals("wrong123")
```

Corrected condition:

```java
password.equals("admin123")
```

The original source file is backed up before modification.

## E-Commerce Bug-Fixing Agent

The project includes a Java-based E-Commerce Bug-Fixing Agent that demonstrates bug investigation and controlled fixing in a sample shopping application.

### E-Commerce Application Features

- View available products.
- Add products to the shopping cart.
- View cart items.
- Calculate the cart total.
- Perform checkout.

### E-Commerce Application Components
_______________________________________________________________________________________________
| Java Class                    |              Responsibility                                 |
|_____________________________________________________________________________________________|
| Product.java                  | Stores product ID, name, price, and stock                   |
| ProductService.java           | Manages available products                                  |
| Cart.java                     | Handles cart items, total calculation, and stock validation |
| Order.java                    | Represents customer order details                           |
| CheckoutService.java          | Handles checkout processing                                 |
| EcommerceApp.java             | Provides the console-based shopping application menu        |
|_____________________________________________________________________________________________|

### Supported Bug Fixes

**BUG-109: Incorrect Cart Total Calculation**

- Issue: The cart total is overwritten instead of accumulating the prices of multiple products.
- Expected result: Laptop (Rs. 55,000) + Headphones (Rs. 2,000) = Rs. 57,000.
- Fix: Replace the incorrect assignment operation with an addition-assignment operation.

**BUG-110: Out-of-Stock Product Added to Cart**

- Issue: Stock validation does not correctly reject products with zero available stock.
- Expected result: Products with zero stock should not be added to the cart.
- Fix: Update the stock condition to reject zero as well as negative stock values.

### Agent Workflow

1. Retrieve and read configured bug tickets.
2. Extract bug details, reproduction steps, expected results, and affected file paths.
3. Inspect the affected Java source code.
4. Identify supported incorrect code patterns.
5. Create a backup before modifying the source file.
6. Apply a predefined fix when a matching pattern is found.
7. Review the modified source code.
8. Execute regression tests.
9. Display the QA readiness result.

### Source-Code Backup and Recovery

Before applying a predefined fix, the Bug Fix Generator creates a backup of the affected Java source file.

For the e-commerce application:

- Original file: `Cart.java`
- Backup file: `Cart.java.bak`

The backup preserves the original source code so that the previous implementation can be recovered if required.

The agent checks for known code patterns before modifying a file. It can also report when a bug is already fixed or when no supported fix pattern is found.

### Code Review

The Code Review Agent verifies whether the expected code changes have been applied.

- BUG-109: Checks the cart total calculation.
- BUG-110: Checks the stock validation condition.

### Regression Testing

The project includes automated regression checks for the e-commerce application and other supported bug scenarios.

The regression testing workflow checks application behaviour against predefined expected results.

### Example Regression Test Results

```text
===== E-COMMERCE REGRESSION TESTING =====

TEST 1: Cart Total Calculation
PASS: Cart total is Rs. 57000.

TEST 2: Out-of-Stock Validation
PASS: Zero-stock product was rejected.

===== REGRESSION TEST SUMMARY =====
RESULT: ALL TESTS PASSED.
Tests Passed: 2/2
```

The dashboard's broader regression workflow also executes the configured project-defined test cases.

## Automated QA Testing

The main application performs five internal validation checks.
____________________________________
| Test Case |   Descriptio         |
|__________________________________|
| TC01      | Bug ID Validation    |
| TC02      | Bug Title Validation |
| TC03      | Bug Analysis         |
| TC04      | Priority Calculation |
| TC05      | Fix Suggestion       |
|__________________________________|

### Sample QA Test Result

```text
Total Tests: 5
Passed: 5
Failed: 0
Overall Result: ALL TESTS PASSED
```

## Automated Execution and Verification

The application uses Java ProcessBuilder to automate compilation and execution of the modified sample login application.

### Verification Workflow

1. Compile the modified Java source file.
2. Check whether compilation succeeds.
3. Execute the compiled application.
4. Capture the program output.
5. Compare actual output with expected output.
6. Generate an automated verification report.

### Sample Verification Result

```text
AUTOMATED VERIFICATION REPORT

Compilation: PASS
Application Execution: PASS
Expected Output: FOUND

Actual Output:
Login Successful!

Overall Result: PASS
```

## QA Deployment Readiness Check

The E-Commerce Bug-Fixing Agent includes a final QA readiness check.

The system checks two conditions:

- Code review must be approved.
- Regression testing must pass.

If both conditions are satisfied, the application displays:

```text
===== QA DEPLOYMENT CHECK =====

CODE REVIEW: APPROVED
REGRESSION TESTING: PASSED
QA DEPLOYMENT STATUS: APPROVED
```

If either condition fails, QA readiness is blocked.

This is a simulated deployment approval check. It does not deploy the application to an actual QA or production server.

## Current Implementation and Limitations

- Bug analysis and fix suggestions use rule-based Java logic.
- The login source-code modification supports a specific predefined bug pattern.
- The E-Commerce Bug-Fixing Agent supports predefined bug patterns, including cart total calculation and stock validation.
- The agent does not independently understand or modify arbitrary application source code.
- Code review uses predefined validation rules.
- Automated regression tests cover implemented and configured test scenarios.
- Automated verification checks the expected output of the sample login application.
- Jira integration retrieves and processes configured Jira issues; it does not guarantee that every issue can be automatically fixed.
- Jira status transitions may require manual review and approval.
- Payment processing in the sample application is simulated.
- QA deployment approval is simulated and does not deploy an application to a real server.
- The e-commerce application is console-based, not a fully developed browser-based shopping website.

## Future Enhancements

- Integrate additional issue-tracking platforms such as Azure DevOps.
- Implement LLM-based intelligent bug analysis.
- Support more source-code patterns and programming languages.
- Generate context-aware code patches.
- Improve automated bug reproduction and verification.
- Expand regression testing coverage.
- Integrate CI/CD pipelines.
- Deploy verified fixes to a real QA environment.
- Introduce more advanced automated code review capabilities.

## Conclusion

The AI-Assisted Bug Fixing Agent demonstrates a structured approach to software bug management by combining bug analysis, priority detection, fix recommendations, code-change proposal generation, controlled source-code modification, Jira integration, automated execution, code review, regression testing, and QA deployment readiness checks.

The project provides a foundation for developing more advanced automated debugging systems with intelligent code analysis, broader issue-tracking integration, and real QA deployment capabilities.