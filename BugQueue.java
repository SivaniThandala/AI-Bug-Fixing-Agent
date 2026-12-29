
import java.util.ArrayList;
import java.util.List;

public class BugQueue {

    private List<Bug> bugs = new ArrayList<>();

    public BugQueue() {

        bugs.add(new Bug(
            "BUG-101",
            "Login button not working",
            "User cannot log in after entering valid credentials.",
            "Open login page, enter credentials and click Login."
        ));

        bugs.add(new Bug(
            "BUG-102",
            "Payment transaction failed",
            "Payment fails even when valid payment details are entered.",
            "Open payment page, enter details and submit payment."
        ));

        bugs.add(new Bug(
            "BUG-103",
            "Dashboard data not displaying",
            "Customer dashboard does not display account information.",
            "Login and navigate to customer dashboard."
        ));

        bugs.add(new Bug(
            "BUG-104",
            "Application loading slowly",
            "Application takes too long to load the home page.",
            "Open the application home page and observe loading time."
        ));
                bugs.add(new Bug(
            "BUG-105",
            "Registration form not submitting",
            "User cannot submit the registration form after entering valid details.",
            "Open registration page, fill all required fields and click Submit."
        ));

        bugs.add(new Bug(
            "BUG-106",
            "Password reset email not received",
            "User does not receive the password reset email.",
            "Open forgot password page, enter email and request password reset."
        ));

        bugs.add(new Bug(
            "BUG-107",
            "Search results not displaying",
            "Search results are not displaying after entering a valid keyword.",
            "Open search page, enter a keyword and click Search."
        ));

        bugs.add(new Bug(
            "BUG-108",
            "Application crashes when saving profile",
            "Application crashes when the user tries to save profile information.",
            "Open profile page, update details and click Save."
        ));
    }

    public List<Bug> getAllBugs() {
        return bugs;
    }

    public Bug getBugById(String id) {

        for (Bug bug : bugs) {

            if (bug.getBugId().equalsIgnoreCase(id)) {
                return bug;
            }
        }

        return null;
    }

    public void displayQueue() {

        System.out.println("===== BUG QUEUE =====");

        for (Bug bug : bugs) {

            System.out.println(
                bug.getBugId() + " - " + bug.getTitle()
            );
        }
    }
}
