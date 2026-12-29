
public class FixGenerator {

    public String generateFix(Bug bug) {

        String issue = (bug.getTitle() + " " +
                        bug.getDescription()).toLowerCase();

        if (issue.contains("crash")) {

            return "Suggested Fix: Application Crash During Profile Save\n\n"
                 + "1. Check application logs for runtime exceptions.\n"
                 + "2. Validate profile information before saving.\n"
                 + "3. Handle null values and invalid inputs.\n"
                 + "4. Check database save operations.\n"
                 + "5. Add proper exception handling.\n";

        } else if (issue.contains("registration") ||
                   issue.contains("form ") ||
                   issue.contains("form.") ||
                   issue.contains("form,")) {

            return "Suggested Fix: Registration Form\n\n"
                 + "1. Validate all required fields.\n"
                 + "2. Check input formats and constraints.\n"
                 + "3. Verify form submission logic.\n"
                 + "4. Display validation error messages.\n"
                 + "5. Check database registration operations.\n";

        } else if (issue.contains("email") || issue.contains("reset")) {

            return "Suggested Fix: Password Reset Email\n\n"
                 + "1. Verify the registered email address.\n"
                 + "2. Check SMTP server configuration.\n"
                 + "3. Verify email service connectivity.\n"
                 + "4. Check spam and email delivery status.\n"
                 + "5. Handle email delivery failures.\n";

        } else if (issue.contains("search")) {

            return "Suggested Fix: Search Functionality\n\n"
                 + "1. Validate the search input.\n"
                 + "2. Check database search queries.\n"
                 + "3. Verify API response data.\n"
                 + "4. Check search filtering logic.\n"
                 + "5. Display appropriate results or messages.\n";

        } else if (issue.contains("login") || issue.contains("password")) {

            return "Suggested Fix: Login Authentication\n\n"
                 + "1. Validate username and password.\n"
                 + "2. Check user credentials securely.\n"
                 + "3. Display proper error messages.\n"
                 + "4. Handle authentication failures.\n";

        } else if (issue.contains("payment") ||
                   issue.contains("transaction")) {

            return "Suggested Fix: Payment Processing\n\n"
                 + "1. Validate payment details.\n"
                 + "2. Verify the payment gateway response.\n"
                 + "3. Prevent duplicate transactions.\n"
                 + "4. Update payment status only after confirmation.\n";

        } else if (issue.contains("dashboard") ||
                   issue.contains("display")) {

            return "Suggested Fix: Dashboard Display\n\n"
                 + "1. Check API response data.\n"
                 + "2. Handle empty or missing data.\n"
                 + "3. Verify frontend data rendering.\n"
                 + "4. Display appropriate error messages.\n";

        } else if (issue.contains("button") ||
                   issue.contains("click")) {

            return "Suggested Fix: Button Functionality\n\n"
                 + "1. Verify button event listeners.\n"
                 + "2. Check whether the click event is triggered.\n"
                 + "3. Validate the associated function.\n"
                 + "4. Check browser console errors.\n";

        } else if (issue.contains("slow") ||
                   issue.contains("loading")) {

            return "Suggested Fix: Performance Issue\n\n"
                 + "1. Optimise database queries.\n"
                 + "2. Check API response time.\n"
                 + "3. Reduce unnecessary processing.\n"
                 + "4. Check server performance.\n";

        } else {

            return "Suggested Fix: Manual Investigation Required\n\n"
                 + "1. Review the reported issue.\n"
                 + "2. Analyse application logs.\n"
                 + "3. Reproduce the reported bug.\n"
                 + "4. Identify the affected code.\n"
                 + "5. Implement and verify the correction.\n";
        }
    }
}
