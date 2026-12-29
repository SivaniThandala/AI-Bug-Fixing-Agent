public class BugFixTest {

    public static void main(String[] args) {

        BugTicketReader reader = new BugTicketReader();
        BugInvestigationAgent investigator = new BugInvestigationAgent();
        BugFixGenerator fixGenerator = new BugFixGenerator();

        // Test BUG-109
        System.out.println("===== PROCESSING BUG-109 =====");

        BugTicket bug109 = reader.readTicket("BUG-109.txt");

        System.out.println(investigator.investigate(bug109));

        System.out.println("\n===== APPLYING FIX =====");

        System.out.println(fixGenerator.applyFix(bug109));

        // Test BUG-110
        System.out.println("\n===== PROCESSING BUG-110 =====");

        BugTicket bug110 = reader.readTicket("BUG-110.txt");

        System.out.println(investigator.investigate(bug110));

        System.out.println("\n===== APPLYING FIX =====");

        System.out.println(fixGenerator.applyFix(bug110));
    }
}