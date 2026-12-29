
public class TestRunner {

    public String runTests(Bug bug, BugAnalyzer analyzer,
                           FixGenerator fixGenerator) {

        int passed = 0;
        int failed = 0;

        StringBuilder report = new StringBuilder();

        report.append("========== QA TEST REPORT ==========\n\n");

        // Test Case 1: Check Bug ID
        if (bug.getBugId() != null && !bug.getBugId().isEmpty()) {
            report.append("TC01 - Bug ID Validation: PASS\n");
            passed++;
        } else {
            report.append("TC01 - Bug ID Validation: FAIL\n");
            failed++;
        }

        // Test Case 2: Check Bug Title
        if (bug.getTitle() != null && !bug.getTitle().isEmpty()) {
            report.append("TC02 - Bug Title Validation: PASS\n");
            passed++;
        } else {
            report.append("TC02 - Bug Title Validation: FAIL\n");
            failed++;
        }

        // Test Case 3: Check Bug Analysis
        String analysis = analyzer.analyzeBug(bug);

        if (analysis != null && !analysis.isEmpty()) {
            report.append("TC03 - Bug Analysis: PASS\n");
            passed++;
        } else {
            report.append("TC03 - Bug Analysis: FAIL\n");
            failed++;
        }

        // Test Case 4: Check Priority
        String priority = analyzer.calculatePriority(bug);

        if (priority.equals("HIGH") ||
            priority.equals("MEDIUM") ||
            priority.equals("LOW")) {

            report.append("TC04 - Priority Calculation: PASS\n");
            passed++;

        } else {
            report.append("TC04 - Priority Calculation: FAIL\n");
            failed++;
        }

        // Test Case 5: Check Fix Suggestion
        String fix = fixGenerator.generateFix(bug);

        if (fix != null && !fix.isEmpty()) {
            report.append("TC05 - Fix Suggestion: PASS\n");
            passed++;
        } else {
            report.append("TC05 - Fix Suggestion: FAIL\n");
            failed++;
        }

        report.append("\n========== TEST SUMMARY ==========\n");
        report.append("Total Tests: " + (passed + failed) + "\n");
        report.append("Passed: " + passed + "\n");
        report.append("Failed: " + failed + "\n");

        if (failed == 0) {
            report.append("Overall Result: ALL TESTS PASSED\n");
        } else {
            report.append("Overall Result: SOME TESTS FAILED\n");
        }

        return report.toString();
    }
}
