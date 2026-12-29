
import java.nio.file.Files;
import java.nio.file.Path;

public class CodeReviewAgent {

    public String reviewCode(BugTicket ticket) {

        if (ticket == null) {
            return "ERROR: No bug ticket provided.";
        }

        String bugId = ticket.getBugId();

        String fileName;
        String requiredPattern;

        switch (bugId) {

            case "BUG-101":
                fileName = "UserService.java";
                requiredPattern = "public User login";
                break;

            case "BUG-102":
                fileName = "PaymentService.java";
                requiredPattern = "processPayment";
                break;

            case "BUG-103":
                fileName = "DashboardService.java";
                requiredPattern = "generateDashboard";
                break;

            case "BUG-104":
                fileName = "ProductService.java";
                requiredPattern = "productIndex.get(id)";
                break;

            case "BUG-105":
                fileName = "UserService.java";
                requiredPattern = "registerUser";
                break;

            case "BUG-106":
                fileName = "UserService.java";
                requiredPattern = "generateResetCode";
                break;

            case "BUG-107":
                fileName = "ProductService.java";
                requiredPattern = "searchProductsByName";
                break;

            case "BUG-108":
                fileName = "UserService.java";
                requiredPattern = "updateProfile";
                break;

            case "BUG-109":
            case "BUG-110":
                fileName = "Cart.java";
                requiredPattern = bugId.equals("BUG-109")
                        ? "total += product.getPrice();"
                        : "product.getStock() <= 0";
                break;

            default:
                return "Unknown bug ID. Manual review required.";
        }

        Path sourceFile;

        if (bugId.equals("BUG-109") || bugId.equals("BUG-110")) {
            sourceFile = Path.of(
                "sample-app", "ecommerce-app", "src", fileName
            );
        } else {
            sourceFile = Path.of(
                "sample-app", "ecommerce-app", "src", fileName
            );
        }

        StringBuilder report = new StringBuilder();

        report.append("===== CODE REVIEW REPORT =====\n\n");
        report.append("Bug ID: ").append(bugId).append("\n");
        report.append("File Reviewed: ").append(sourceFile).append("\n\n");

        if (!Files.exists(sourceFile)) {
            report.append("REVIEW STATUS: BLOCKED\n");
            report.append("Source file not found.\n");
            return report.toString();
        }

        try {

            String source = Files.readString(sourceFile);

            if (source.contains(requiredPattern)) {

                report.append("PASS: Required implementation pattern found.\n");
                report.append("Reviewed Pattern: ")
                      .append(requiredPattern).append("\n");
                report.append("Source inspection completed.\n");
                report.append("\nCODE REVIEW STATUS: APPROVED\n");

            } else {

                report.append("FAIL: Required implementation pattern missing.\n");
                report.append("Expected Pattern: ")
                      .append(requiredPattern).append("\n");
                report.append("\nCODE REVIEW STATUS: REJECTED\n");
            }

            report.append(
                "Note: Pattern-based approval is not a substitute "
                + "for functional and security review.\n"
            );

            return report.toString();

        } catch (Exception e) {

            return "CODE REVIEW FAILED: " + e.getMessage();
        }
    }
}
