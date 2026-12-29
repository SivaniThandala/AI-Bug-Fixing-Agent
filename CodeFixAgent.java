
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CodeFixAgent {

    public String generateProposal(Bug bug) {

        String issue = (bug.getTitle() + " " +
                        bug.getDescription()).toLowerCase();

        String affectedArea;
        String proposedChange;

        if (issue.contains("crash")) {
            affectedArea = "Profile Save / Exception Handling";
            proposedChange =
                "1. Inspect profile save operations.\n" +
                "2. Validate input fields before saving.\n" +
                "3. Handle runtime exceptions.\n" +
                "4. Add error logging.";
        } else if (issue.contains("payment") ||
                   issue.contains("transaction")) {
            affectedArea = "Payment Processing";
            proposedChange =
                "1. Validate payment details.\n" +
                "2. Handle gateway failures.\n" +
                "3. Prevent duplicate transactions.\n" +
                "4. Verify transaction status.";
        } else if (issue.contains("login") ||
                   issue.contains("password")) {
            affectedArea = "Authentication";
            proposedChange =
                "1. Validate login credentials.\n" +
                "2. Check authentication logic.\n" +
                "3. Handle invalid credentials securely.";
        } else if (issue.contains("registration") ||
                   issue.contains("form ")) {
            affectedArea = "Registration Form";
            proposedChange =
                "1. Validate mandatory fields.\n" +
                "2. Check form submission logic.\n" +
                "3. Handle invalid input.";
        } else if (issue.contains("email") ||
                   issue.contains("reset")) {
            affectedArea = "Email Service";
            proposedChange =
                "1. Verify email service configuration.\n" +
                "2. Check email delivery response.\n" +
                "3. Handle delivery failures.";
        } else if (issue.contains("search")) {
            affectedArea = "Search Functionality";
            proposedChange =
                "1. Validate search input.\n" +
                "2. Review search query logic.\n" +
                "3. Handle empty search results.";
        } else if (issue.contains("dashboard") ||
                   issue.contains("display")) {
            affectedArea = "Dashboard Display";
            proposedChange =
                "1. Verify API response data.\n" +
                "2. Check data rendering logic.\n" +
                "3. Handle missing data.";
        } else if (issue.contains("slow") ||
                   issue.contains("loading")) {
            affectedArea = "Application Performance";
            proposedChange =
                "1. Inspect slow operations.\n" +
                "2. Review database queries.\n" +
                "3. Check API response time.";
        } else {
            affectedArea = "Requires Manual Investigation";
            proposedChange =
                "1. Reproduce the reported issue.\n" +
                "2. Inspect application logs.\n" +
                "3. Identify the affected source code.";
        }

        return "CODE FIX AGENT - PROPOSED CHANGE\n\n"
             + "Bug ID: " + bug.getBugId() + "\n"
             + "Bug Title: " + bug.getTitle() + "\n"
             + "Reproduction Steps: " + bug.getReproductionSteps()
             + "\n\nAffected Area: " + affectedArea
             + "\n\nProposed Code Changes:\n" + proposedChange
             + "\n\nImplementation Status: PROPOSAL GENERATED"
             + "\n\nDeveloper Review: REQUIRED"
             + "\nOriginal source code has not been modified.";
    }

    public String saveProposal(Bug bug) {

        File folder = new File("bug-reports");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(
            folder, bug.getBugId() + "-proposed-fix.txt"
        );

        try (FileWriter writer = new FileWriter(file)) {

            String proposal = generateProposal(bug);
            writer.write(proposal);

            return "Proposal saved successfully:\n"
                 + file.getPath();

        } catch (IOException e) {

            return "Unable to save proposal: " + e.getMessage();
        }
    }

    // Applies a controlled fix to the sample login application.
    public String applySampleLoginFix() {

        Path sourceFile = Path.of(
            "sample-app", "src", "LoginApp.java"
        );

        Path backupFile = Path.of(
            "sample-app", "src", "LoginApp.java.bak"
        );

        String incorrectCondition =
            "username.equals(\"admin\") && password.equals(\"wrong123\")";

        String correctedCondition =
            "username.equals(\"admin\") && password.equals(\"admin123\")";

        try {

            if (!Files.exists(sourceFile)) {
                return "ERROR: Sample application source file not found.";
            }

            String source = Files.readString(sourceFile);

            if (source.contains(correctedCondition)) {
                return "The sample login bug is already fixed.";
            }

            if (!source.contains(incorrectCondition)) {
                return "ERROR: Expected bug pattern not found. No changes made.";
            }

            Files.copy(
                sourceFile,
                backupFile,
                StandardCopyOption.REPLACE_EXISTING
            );

            String updatedSource = source.replace(
                incorrectCondition,
                correctedCondition
            );

            Files.writeString(sourceFile, updatedSource);

            return "SOURCE CODE MODIFIED SUCCESSFULLY\n\n"
                 + "File: " + sourceFile
                 + "\nBackup: " + backupFile
                 + "\nChange: wrong123 replaced with admin123"
                 + "\nStatus: PATCH APPLIED";

        } catch (IOException e) {

            return "SOURCE CODE MODIFICATION FAILED: "
                 + e.getMessage();
        }
    }

public String runAutomatedVerification() {

    try {

        File appFolder = new File("sample-app");
        File outputFolder = new File(appFolder, "out");

        if (!outputFolder.exists()) {
            outputFolder.mkdirs();
        }

        // Step 1: Compile the sample application
        ProcessBuilder compileBuilder = new ProcessBuilder(
            "javac", "-d", "out", "src/LoginApp.java"
        );

        compileBuilder.directory(appFolder);
        compileBuilder.redirectErrorStream(true);

        Process compileProcess = compileBuilder.start();

        StringBuilder compileOutput = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(compileProcess.getInputStream()))) {

            String line;

            while ((line = reader.readLine()) != null) {
                compileOutput.append(line).append("\n");
            }
        }

        int compileResult = compileProcess.waitFor();

        if (compileResult != 0) {
            return "COMPILATION FAILED\n\n" + compileOutput;
        }

        // Step 2: Run the compiled application
        ProcessBuilder runBuilder = new ProcessBuilder(
            "java", "-cp", "out", "LoginApp"
        );

        runBuilder.directory(appFolder);
        runBuilder.redirectErrorStream(true);

        Process runProcess = runBuilder.start();

        StringBuilder runOutput = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(runProcess.getInputStream()))) {

            String line;

            while ((line = reader.readLine()) != null) {
                runOutput.append(line).append("\n");
            }
        }

        int runResult = runProcess.waitFor();

        if (runResult != 0) {
            return "APPLICATION EXECUTION FAILED\n\n" + runOutput;
        }

        // Step 3: Verify expected result
        if (runOutput.toString().contains("Login Successful!")) {

            return "AUTOMATED VERIFICATION REPORT\n\n"
                 + "Compilation: PASS\n"
                 + "Application Execution: PASS\n"
                 + "Expected Output: FOUND\n\n"
                 + "Actual Output:\n" + runOutput
                 + "\nOverall Result: PASS";

        } else {

            return "AUTOMATED VERIFICATION REPORT\n\n"
                 + "Compilation: PASS\n"
                 + "Application Execution: PASS\n"
                 + "Expected Output: NOT FOUND\n\n"
                 + "Actual Output:\n" + runOutput
                 + "\nOverall Result: FAIL";
        }

    } catch (Exception e) {

        return "VERIFICATION ERROR: " + e.getMessage();
    }
}

}
