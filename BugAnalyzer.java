
public class BugAnalyzer {

    public String analyzeBug(Bug bug) {

        String title = bug.getTitle().toLowerCase();
        String description = bug.getDescription().toLowerCase();

        String issue = title + " " + description;

        if (issue.contains("login") || issue.contains("password")) {

            return "Possible Root Cause: Authentication failure.\n"
                 + "Suggested Investigation: Check login validation, "
                 + "password verification and authentication API.";

        } else if (issue.contains("payment") || issue.contains("transaction")) {

            return "Possible Root Cause: Payment processing failure.\n"
                 + "Suggested Investigation: Check payment gateway response, "
                 + "transaction status and payment validation.";

        } else if (issue.contains("dashboard") || issue.contains("display")) {

            return "Possible Root Cause: UI rendering or data loading issue.\n"
                 + "Suggested Investigation: Check API response, "
                 + "frontend rendering and database connectivity.";

        } else if (issue.contains("crash")) {

            return "Possible Root Cause: Application runtime failure.\n"
                 + "Suggested Investigation: Check application logs, "
                 + "exception handling and profile save operations.";

        } else if (issue.contains("registration") ||
                   issue.contains("form ") ||
                   issue.contains("form.") ||
                   issue.contains("form,")) {

            return "Possible Root Cause: Form validation failure.\n"
                 + "Suggested Investigation: Check required fields, "
                 + "input validation and form submission logic.";

        } else if (issue.contains("email") || issue.contains("reset")) {

            return "Possible Root Cause: Email delivery failure.\n"
                 + "Suggested Investigation: Check email service, "
                 + "SMTP configuration and password reset workflow.";

        } else if (issue.contains("search")) {

            return "Possible Root Cause: Search functionality failure.\n"
                 + "Suggested Investigation: Check search query, "
                 + "database filtering and search API response.";

        } else if (issue.contains("button") || issue.contains("click")) {

            return "Possible Root Cause: Button event handling failure.\n"
                 + "Suggested Investigation: Check event listeners, "
                 + "button functionality and JavaScript errors.";

        } else if (issue.contains("slow") || issue.contains("loading")) {

            return "Possible Root Cause: Performance or response delay.\n"
                 + "Suggested Investigation: Check API response time, "
                 + "database queries and server performance.";

        } else {

            return "Possible Root Cause: Unable to identify automatically.\n"
                 + "Suggested Investigation: Review reproduction steps, "
                 + "application logs and related source code.";
        }
    }

    public String calculatePriority(Bug bug) {

        String issue = (bug.getTitle() + " " +
                        bug.getDescription()).toLowerCase();

        if (issue.contains("payment") ||
            issue.contains("crash") ||
            issue.contains("security")) {

            return "HIGH";

        } else if (issue.contains("login") ||
                   issue.contains("dashboard") ||
                   issue.contains("registration") ||
                   issue.contains("password")) {

            return "MEDIUM";

        } else {

            return "LOW";
        }
    }
}
