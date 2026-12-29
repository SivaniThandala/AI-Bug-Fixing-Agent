
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class BugInvestigationAgent {

    public String investigate(BugTicket ticket) {

        if (ticket == null) {
            return "ERROR: No bug ticket provided.";
        }

        String bugId = ticket.getBugId();

        // Map each bug to the source file containing its implementation
        String fileName;

        switch (bugId) {

            case "BUG-101":
            case "BUG-105":
            case "BUG-106":
            case "BUG-108":
                fileName = "UserService.java";
                break;

            case "BUG-102":
                fileName = "PaymentService.java";
                break;

            case "BUG-103":
                fileName = "DashboardService.java";
                break;

            case "BUG-104":
            case "BUG-107":
                fileName = "ProductService.java";
                break;

            case "BUG-109":
            case "BUG-110":
                fileName = "Cart.java";
                break;

            default:
                return "Unknown bug ID. Manual investigation required.";
        }

        Path sourceFile = Path.of(
            "sample-app", "ecommerce-app", "src", fileName
        );

        StringBuilder report = new StringBuilder();

        report.append("===== SOURCE CODE INVESTIGATION =====\n\n");
        report.append("Bug ID: ").append(bugId).append("\n");
        report.append("Bug Title: ").append(ticket.getTitle()).append("\n");
        report.append("Affected File: ").append(sourceFile).append("\n\n");

        if (!Files.exists(sourceFile)) {
            report.append("INVESTIGATION STATUS: BLOCKED\n");
            report.append("Required source file not found.\n");
            return report.toString();
        }

        try {

            List<String> lines = Files.readAllLines(sourceFile);
            String source = String.join("\n", lines);

            report.append("SOURCE CODE INSPECTION:\n");

            for (int i = 0; i < lines.size(); i++) {
                report.append("Line ")
                      .append(i + 1)
                      .append(": ")
                      .append(lines.get(i))
                      .append("\n");
            }

            report.append("\nINVESTIGATION RESULT:\n");

            boolean implemented = false;

            switch (bugId) {

                case "BUG-101":
                    implemented = source.contains("public User login")
                            && source.contains("user.getPassword().equals(password)");
                    report.append("Login validation implementation inspected.\n");
                    break;

                case "BUG-102":
                    implemented = source.contains("processPayment")
                            && source.contains("PAYMENT FAILED");
                    report.append("Payment processing implementation inspected.\n");
                    break;

                case "BUG-103":
                    implemented = source.contains("generateDashboard")
                            && source.contains("CUSTOMER DASHBOARD");
                    report.append("Customer dashboard implementation inspected.\n");
                    break;

                case "BUG-104":
                    implemented = source.contains("productIndex")
                            && source.contains("productIndex.get(id)");
                    report.append("Indexed product lookup implementation inspected.\n");
                    break;

                case "BUG-105":
                    implemented = source.contains("registerUser")
                            && source.contains("Registration successful!");
                    report.append("User registration implementation inspected.\n");
                    break;

                case "BUG-106":
                    implemented = source.contains("generateResetCode")
                            && source.contains("resetCodes")
                            && source.contains("resetPassword");
                    report.append("OTP-based password reset implementation inspected.\n");
                    break;

                case "BUG-107":
                    implemented = source.contains("searchProductsByName")
                            && source.contains("toLowerCase()");
                    report.append("Product search implementation inspected.\n");
                    break;

                case "BUG-108":
                    implemented = source.contains("updateProfile")
                            && source.contains("setFullName")
                            && source.contains("setPhone")
                            && source.contains("setAddress");
                    report.append("User profile update implementation inspected.\n");
                    break;

                case "BUG-109":
                    implemented = source.contains("total += product.getPrice();");
                    report.append("Cart total calculation inspected.\n");
                    break;

                case "BUG-110":
                    implemented = source.contains("product.getStock() <= 0");
                    report.append("Stock validation inspected.\n");
                    break;
            }

            if (implemented) {
                report.append("Required implementation pattern found.\n");
                report.append("Investigation Status: COMPLETED\n");
            } else {
                report.append("Required implementation pattern not found.\n");
                report.append("Investigation Status: BLOCKED\n");
            }

            report.append(
                "Note: Investigation does not mean the bug is fixed. "
                + "Regression testing and code review are required.\n"
            );

            return report.toString();

        } catch (IOException e) {

            return "INVESTIGATION FAILED: " + e.getMessage();
        }
    }
}
