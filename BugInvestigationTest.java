public class BugInvestigationTest {

    public static void main(String[] args) {

        BugTicketReader reader = new BugTicketReader();
        BugInvestigationAgent investigator = new BugInvestigationAgent();

        System.out.println("===== TESTING BUG-109 =====");

        BugTicket bug109 = reader.readTicket("BUG-109.txt");
        System.out.println("BUG-109 affected file: " + bug109.getAffectedFile());
        System.out.println(investigator.investigate(bug109));

        System.out.println("\n===== TESTING BUG-110 =====");

        BugTicket bug110 = reader.readTicket("BUG-110.txt");
        System.out.println("BUG-110 affected file: " + bug110.getAffectedFile());
        System.out.println(investigator.investigate(bug110));
    }
}