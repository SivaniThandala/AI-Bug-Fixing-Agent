
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BugFixGenerator {

    public String applyFix(BugTicket ticket) {

        if (ticket == null) {
            return "ERROR: No bug ticket provided.";
        }

        String bugId = ticket.getBugId();

        // =====================================
        // BUG-101: AUTOMATIC LOGIN BUG FIX
        // =====================================

        if ("BUG-101".equals(bugId)) {

            Path sourceFile = Path.of(
                "sample-app", "src", "LoginApp.java"
            );

            if (!Files.exists(sourceFile)) {
                return "BUG-101 FIX BLOCKED: LoginApp.java not found.";
            }

            try {

                String source = Files.readString(sourceFile);

                String faultyCondition =
                    "if (username.equals(\"admin\") && password.equals(\"wrong123\")) {";

                String correctedCondition =
                    "if (\"admin\".equals(username) && \"admin123\".equals(password)) {";

                if (source.contains(correctedCondition)) {
                    return "BUG-101 ALREADY FIXED. No changes required.";
                }

                if (source.contains(faultyCondition)) {

                    String updatedSource = source.replace(
                        faultyCondition,
                        correctedCondition
                    );

                    Path backupFile =
                        Path.of(sourceFile + ".bak");

                    if (!Files.exists(backupFile)) {
                        Files.copy(sourceFile, backupFile);
                    }

                    Files.writeString(sourceFile, updatedSource);

                    return "BUG-101 FIX APPLIED SUCCESSFULLY!\n"
                        + "Modified File: " + sourceFile + "\n"
                        + "Backup Created: " + backupFile;

                }

                if (source.contains("UserService userService")
                        && source.contains("userService.login(username, password)")) {

                    return "BUG-101: CURRENT LOGIN IMPLEMENTATION "
                        + "USES USER SERVICE.\n"
                        + "Login validation already exists.\n"
                        + "No source modification required.";
                }

                return "BUG-101 FIX BLOCKED.\n"
                    + "Original faulty login condition not found.\n"
                    + "Manual investigation required.";

            } catch (IOException e) {
                return "BUG-101 FIX FAILED: " + e.getMessage();
            }
        }

        // =====================================
        // BUG-102 TO BUG-108: FEATURE VERIFICATION
        // =====================================

        String featureFile = null;
        String requiredPattern = null;

        switch (bugId) {

            case "BUG-102":
                featureFile = "PaymentService.java";
                requiredPattern = "processPayment";
                break;

            case "BUG-103":
                featureFile = "DashboardService.java";
                requiredPattern = "generateDashboard";
                break;

            case "BUG-104":
                featureFile = "ProductService.java";
                requiredPattern = "productIndex";
                break;

            case "BUG-105":
                featureFile = "UserService.java";
                requiredPattern = "registerUser";
                break;

            case "BUG-106":
                featureFile = "UserService.java";
                requiredPattern = "generateResetCode";
                break;

            case "BUG-107":
                featureFile = "ProductService.java";
                requiredPattern = "searchProductsByName";
                break;

            case "BUG-108":
                featureFile = "UserService.java";
                requiredPattern = "updateProfile";
                break;
        }

        if (featureFile != null) {

            Path path = Path.of(
                "sample-app", "ecommerce-app", "src", featureFile
            );

            if (!Files.exists(path)) {
                return "FIX BLOCKED: Feature source file not found: " + path;
            }

            try {

                String source = Files.readString(path);

                if (source.contains(requiredPattern)) {

                    return "FIX VERIFICATION COMPLETED.\n"
                        + "Bug ID: " + bugId + "\n"
                        + "Feature File: " + path + "\n"
                        + "Required Pattern: " + requiredPattern + "\n"
                        + "Implementation already exists.\n"
                        + "No automatic source modification performed.\n"
                        + "Code review and regression testing required.";
                }

                return "FIX BLOCKED: Required implementation not found.";

            } catch (IOException e) {
                return "FIX FAILED: " + e.getMessage();
            }
        }

        // =====================================
        // BUG-109 AND BUG-110: AUTOMATIC FIXES
        // =====================================

        if (!"BUG-109".equals(bugId)
                && !"BUG-110".equals(bugId)) {

            return "Unknown bug ID. No changes made.";
        }

        if (ticket.getAffectedFile() == null
                || ticket.getAffectedFile().isBlank()) {

            return "FIX BLOCKED: Affected file is not specified.";
        }

        Path sourceFile = Path.of(ticket.getAffectedFile());

        if (!Files.exists(sourceFile)) {
            return "FIX BLOCKED: Source file not found: " + sourceFile;
        }

        try {

            String source = Files.readString(sourceFile);
            String updatedSource = source;

            if ("BUG-109".equals(bugId)) {

                if (source.contains("total += product.getPrice();")) {
                    return "BUG-109 is already fixed. No changes required.";
                }

                if (source.contains("total = product.getPrice();")) {

                    updatedSource = source.replace(
                        "total = product.getPrice();",
                        "total += product.getPrice();"
                    );

                } else {
                    return "BUG-109 pattern not found. No changes made.";
                }

            } else if ("BUG-110".equals(bugId)) {

                if (source.contains("product.getStock() <= 0")) {
                    return "BUG-110 is already fixed. No changes required.";
                }

                if (source.contains("product.getStock() < 0")) {

                    updatedSource = source.replace(
                        "product.getStock() < 0",
                        "product.getStock() <= 0"
                    );

                } else {
                    return "BUG-110 pattern not found. No changes made.";
                }
            }

            Path backupFile = Path.of(sourceFile + ".bak");

            if (!Files.exists(backupFile)) {
                Files.copy(sourceFile, backupFile);
            }

            Files.writeString(sourceFile, updatedSource);

            return "FIX APPLIED SUCCESSFULLY!\n"
                + "Bug ID: " + bugId + "\n"
                + "Modified File: " + sourceFile + "\n"
                + "Backup Created: " + backupFile;

        } catch (IOException e) {
            return "FIX FAILED: " + e.getMessage();
        }
    }
}

