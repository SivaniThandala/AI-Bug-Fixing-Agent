
public class BugReproductionAgent {

    public static String reproduceBug(BugTicket ticket) {

        StringBuilder result = new StringBuilder();

        result.append("\n===== AUTOMATIC BUG REPRODUCTION =====\n");
        result.append("Bug ID: ").append(ticket.getBugId()).append("\n");
        result.append("Bug Title: ").append(ticket.getTitle()).append("\n");

        result.append("\nREPRODUCTION STEPS:\n");
        result.append(ticket.getReproductionSteps()).append("\n");

        result.append("\nEXECUTING AUTOMATED TESTS...\n");

        String testOutput = EcommerceRegressionTest.runTests();

        String bugId = ticket.getBugId();

        String passMessage = "PASS: " + bugId;
        String failMessage = "FAIL: " + bugId;

        if (testOutput.contains(passMessage)) {

            result.append("AUTOMATED TEST: PASSED\n");
            result.append("RESULT: Reported defect was not reproduced in current code.\n");

        } else if (testOutput.contains(failMessage)) {

            result.append("AUTOMATED TEST: FAILED\n");
            result.append("RESULT: Potential defect detected. Investigation required.\n");

        } else {

            result.append("AUTOMATED TEST: NOT AVAILABLE\n");
            result.append("RESULT: No matching automated test found.\n");
        }

        result.append("\nEXPECTED RESULT:\n");
        result.append(ticket.getExpectedResult()).append("\n");

        result.append("\nACTUAL RESULT REPORTED:\n");
        result.append(ticket.getActualResult()).append("\n");

        result.append("\nREPRODUCTION STATUS: AUTOMATED CHECK EXECUTED\n");

        return result.toString();
    }
}
