import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;

public class Dashboard extends JFrame {

    private JTextField bugIdField;
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JTextArea stepsArea;
    private JTextArea outputArea;
    private JTextArea historyArea;

    private Bug currentBug;
    private boolean qaPassed = false;
    private BugQueue bugQueue = new BugQueue();
    private int queueIndex = 0;

    private BugAnalyzer analyzer = new BugAnalyzer();
    private FixGenerator fixGenerator = new FixGenerator();
    private TestRunner testRunner = new TestRunner();
    private CodeFixAgent codeFixAgent = new CodeFixAgent();

    public Dashboard() {

        setTitle("AI Bug Fixing Agent - QA Dashboard");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel heading = new JLabel("AI BUG FIXING AGENT");
        heading.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel subtitle = new JLabel(
            "Automated Bug Analysis and QA Management System"
        );

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.add(heading);
        header.add(subtitle);

        mainPanel.add(header, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 8, 8));
        inputPanel.setBorder(
            BorderFactory.createTitledBorder("Bug Information")
        );

        bugIdField = new JTextField("BUG-101");
        titleField = new JTextField();

        descriptionArea = new JTextArea(3, 20);
        stepsArea = new JTextArea(3, 20);

        inputPanel.add(new JLabel("Bug ID:"));
        inputPanel.add(bugIdField);

        inputPanel.add(new JLabel("Bug Title:"));
        inputPanel.add(titleField);

        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(new JScrollPane(descriptionArea));

        inputPanel.add(new JLabel("Reproduction Steps:"));
        inputPanel.add(new JScrollPane(stepsArea));

        JPanel buttonPanel = new JPanel(new GridLayout(2, 4, 8, 8));

        JButton analyzeButton = new JButton("Analyze Bug");
        JButton fixButton = new JButton("Generate Fix");
        JButton testButton = new JButton("Run QA Tests");
        JButton saveButton = new JButton("Save Bug Report");
        JButton deployButton = new JButton("QA Deploy");
        JButton clearButton = new JButton("Clear");
        JButton loadQueueButton = new JButton("Load Next Bug");
        JButton codeFixButton = new JButton("Prepare Code Patch");
        JButton applyFixButton = new JButton("Apply Sample Fix");
        JButton verifyFixButton = new JButton("Verify Fixed Code");
        JButton ecommerceButton = new JButton("E-Commerce Agent");
        JButton jiraButton = new JButton("Fetch Jira Bugs");    

        buttonPanel.add(analyzeButton);
        buttonPanel.add(fixButton);
        buttonPanel.add(testButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(deployButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(loadQueueButton);
        buttonPanel.add(codeFixButton);
        buttonPanel.add(applyFixButton);
        buttonPanel.add(verifyFixButton);
        buttonPanel.add(ecommerceButton);
        buttonPanel.add(jiraButton);

        outputArea = new JTextArea();
        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputScroll.setBorder(
            BorderFactory.createTitledBorder("Agent Activity and QA Results")
        );

        outputScroll.setPreferredSize(new java.awt.Dimension(800, 180));

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(buttonPanel, BorderLayout.CENTER);
        centerPanel.add(outputScroll, BorderLayout.SOUTH);
        JScrollPane historyScroll = new JScrollPane(historyArea);

historyScroll.setBorder(
    BorderFactory.createTitledBorder("Bug History")
);

historyScroll.setPreferredSize(
    new java.awt.Dimension(250, 400)
);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(historyScroll, BorderLayout.EAST);

        add(mainPanel);

        analyzeButton.addActionListener(e -> analyzeBug());
        fixButton.addActionListener(e -> generateFix());
        testButton.addActionListener(e -> runQATests());
        saveButton.addActionListener(e -> saveBugReport());
        deployButton.addActionListener(e -> approveDeployment());

        loadQueueButton.addActionListener(e -> loadNextBug());
        codeFixButton.addActionListener(e -> prepareCodePatch());
        applyFixButton.addActionListener(e -> applySampleFix());
        verifyFixButton.addActionListener(e -> verifyFixedCode());
        ecommerceButton.addActionListener(e -> runEcommerceBugAgent());
        jiraButton.addActionListener(e -> fetchJiraBugs());

        clearButton.addActionListener(e -> {
            titleField.setText("");
            descriptionArea.setText("");
            stepsArea.setText("");
            outputArea.setText("");
            currentBug = null;
        });
    }
    
private void loadNextBug() {

    if (queueIndex >= bugQueue.getAllBugs().size()) {

        JOptionPane.showMessageDialog(
            this, "No more bugs available in the queue!"
        );

        queueIndex = 0;
        return;
    }

    Bug bug = bugQueue.getAllBugs().get(queueIndex);

    bugIdField.setText(bug.getBugId());
    titleField.setText(bug.getTitle());
    descriptionArea.setText(bug.getDescription());
    stepsArea.setText(bug.getReproductionSteps());

    currentBug = bug;

    String analysis = analyzer.analyzeBug(bug);
    String priority = analyzer.calculatePriority(bug);
    String fix = fixGenerator.generateFix(bug);
    String qaReport = testRunner.runTests(
    bug, analyzer, fixGenerator
);
qaPassed = qaReport.contains(
    "Overall Result: ALL TESTS PASSED"
);
historyArea.append(
    "Bug ID: " + bug.getBugId() + "\n" +
    "Title: " + bug.getTitle() + "\n" +
    "Priority: " + priority + "\n" +
    "QA Status: " + (qaPassed ? "PASSED" : "FAILED") +
    "\n-----------------------------\n"
);

    outputArea.setText(
    "AUTOMATIC BUG PROCESSING STARTED\n\n" +
    "BUG DETAILS:\n" + bug.toString() +
    "\n\nBUG ANALYSIS:\n" + analysis +
    "\n\nPRIORITY: " + priority +
    "\n\nSUGGESTED FIX:\n" + fix +
    "\n\nAUTOMATIC QA TEST RESULTS:\n" + qaReport
);

        queueIndex++;
    }

        private boolean createBug() {

            String id = bugIdField.getText().trim();
            String title = titleField.getText().trim();
            String description = descriptionArea.getText().trim();
            String steps = stepsArea.getText().trim();

            if (id.isEmpty() || title.isEmpty() ||
                description.isEmpty() || steps.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please fill in all bug details."
                );

                return false;
            }

            currentBug = new Bug(id, title, description, steps);

            return true;
        }

        private void analyzeBug() {

            if (!createBug()) return;

            String analysis = analyzer.analyzeBug(currentBug);
            String priority = analyzer.calculatePriority(currentBug);

            outputArea.setText(
                "BUG ANALYSIS\n\n" +
                analysis +
                "\nPriority: " + priority +
                "\nStatus: " + currentBug.getStatus()
            );
        }

        private void generateFix() {

            if (!createBug()) return;

            String fix = fixGenerator.generateFix(currentBug);

            outputArea.setText(
                "GENERATED FIX SUGGESTION\n\n" + fix +
                "\nNote: Review and validate the suggestion before implementation."
            );
        }

        private void runQATests() {

        if (!createBug()) return;

        String report = testRunner.runTests(
            currentBug, analyzer, fixGenerator
        );

        qaPassed = report.contains(
            "Overall Result: ALL TESTS PASSED"
        );

        outputArea.setText(report);
    }

        private void saveBugReport() {

            if (!createBug()) return;

            try (FileWriter writer = new FileWriter(
                    "bug-reports/" + currentBug.getBugId() + ".txt")) {

                writer.write(currentBug.toString());

                JOptionPane.showMessageDialog(
                    this, "Bug report saved successfully!"
                );

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(
                    this, "Unable to save report: " + ex.getMessage()
                );
            }
        }

        private void approveDeployment() {

        if (currentBug == null) {
            JOptionPane.showMessageDialog(
                this, "Please load or analyse a bug first."
            );
            return;
        }

        if (!qaPassed) {
            JOptionPane.showMessageDialog(
                this,
            "Deployment blocked!\nQA tests have not passed.\nRun QA tests first."
        );
        return;
    }

    int choice = JOptionPane.showConfirmDialog(
        this,
        "All QA tests passed.\nApprove simulated QA deployment?",
        "Deployment Approval",
        JOptionPane.YES_NO_OPTION
    );

    if (choice == JOptionPane.YES_OPTION) {

        currentBug.setStatus("QA Deployment Approved");

        historyArea.append(
            "Deployment Status: APPROVED\n" +
            "-----------------------------\n"
        );

        outputArea.append(
            "\n\nQA DEPLOYMENT\n" +
            "QA Status: PASSED\n" +
            "Deployment Status: Approval recorded.\n" +
            "Note: No actual server deployment was performed."
        );
    }
}

// ADD THE NEW METHOD HERE

private void prepareCodePatch() {

    if (!createBug()) return;

    String proposal = codeFixAgent.generateProposal(currentBug);

    String savedMessage = codeFixAgent.saveProposal(currentBug);

    outputArea.setText(
        proposal + "\n\n" + savedMessage
    );

    historyArea.append(
        "Code Patch Prepared: " + currentBug.getBugId() +
        "\n-----------------------------\n"
    );
}
private void applySampleFix() {

    String result = codeFixAgent.applySampleLoginFix();

    outputArea.setText(result);

    historyArea.append(
        "Sample Code Fix Applied\n" +
        "-----------------------------\n"
    );
}
private void verifyFixedCode() {

    String result = codeFixAgent.runAutomatedVerification();

    outputArea.setText(result);

    historyArea.append(
        "Automated Code Verification Completed\n" +
        "-----------------------------\n"
    );
}
private void runEcommerceBugAgent() {

    StringBuilder result = new StringBuilder();

    BugInvestigationAgent investigator = new BugInvestigationAgent();
    BugFixGenerator fixGenerator = new BugFixGenerator();
    CodeReviewAgent codeReviewer = new CodeReviewAgent();

    boolean allReviewsApproved = true;

    String[] jiraIssues = {
    "ABFA-3",
    "ABFA-4",
    "ABFA-5",
    "ABFA-6",
    "ABFA-7",
    "ABFA-8",
    "ABFA-9",
    "ABFA-10",
    "ABFA-1",
    "ABFA-2"
};

    for (String issueKey : jiraIssues) {

        result.append("\n===== PROCESSING JIRA ISSUE ")
              .append(issueKey)
              .append(" =====\n\n");

        BugTicket ticket =
                JiraIntegration.getIssueAsBugTicket(issueKey);

        if (ticket == null) {

            result.append("Unable to retrieve Jira ticket.\n\n");
            allReviewsApproved = false;
            continue;
        }

        result.append("JIRA BUG DETAILS:\n");
        result.append("Bug ID: ").append(ticket.getBugId()).append("\n");
        result.append("Title: ").append(ticket.getTitle()).append("\n");
        result.append("Priority: ").append(ticket.getPriority()).append("\n");
        result.append("Status: ").append(ticket.getStatus()).append("\n\n");

// AUTOMATIC BUG REPRODUCTION
result.append(BugReproductionAgent.reproduceBug(ticket));

result.append("\n===== SOURCE CODE INVESTIGATION =====\n");

        result.append(investigator.investigate(ticket));

        result.append("\n===== APPLYING FIX =====\n");

        result.append(fixGenerator.applyFix(ticket));

        result.append("\n\n===== CODE REVIEW =====\n");

        String reviewResult = codeReviewer.reviewCode(ticket);

        result.append(reviewResult);

        if (!reviewResult.contains("CODE REVIEW STATUS: APPROVED")) {
            allReviewsApproved = false;
        }

        result.append("\n\n");
    }

    result.append("\n===== REGRESSION TESTING =====\n");

    String regressionResult = EcommerceRegressionTest.runTests();

    result.append(regressionResult);
    result.append("\n===== TEST EXECUTION REPORT =====\n");

if (regressionResult.contains("RESULT: ALL AVAILABLE TESTS PASSED.")) {

    result.append("Overall Status: PASSED\n");
    result.append("Passed Tests: 10\n");
    result.append("Failed Tests: 0\n");

} else {

    result.append("Overall Status: FAILED\n");
    result.append("Check the regression test output above.\n");

}
result.append("Execution Logs: Available above.\n");

    boolean regressionPassed =
            regressionResult.contains("RESULT: ALL AVAILABLE TESTS PASSED.");

    result.append("\n\n===== QA DEPLOYMENT CHECK =====\n");

   

if (allReviewsApproved && regressionPassed) {

    result.append("CODE REVIEW: APPROVED\n");
    result.append("REGRESSION TESTING: PASSED\n");

    result.append("\n===== JIRA STATUS UPDATE =====\n");

    for (String issueKey : jiraIssues) {

        String updateResult =
                JiraIntegration.moveIssueToDone(issueKey);

        result.append(updateResult).append("\n");
    }

    result.append("\nQA DEPLOYMENT STATUS: APPROVED\n");

} else {

    result.append("\nQA DEPLOYMENT STATUS: BLOCKED\n");
    result.append("Please resolve all review and testing failures.\n");
}

// DISPLAY FINAL REPORT
javax.swing.JTextArea textArea =
        new javax.swing.JTextArea(result.toString(), 30, 80);

textArea.setEditable(false);
textArea.setLineWrap(true);
textArea.setWrapStyleWord(true);

javax.swing.JScrollPane scrollPane =
        new javax.swing.JScrollPane(textArea);

javax.swing.JOptionPane.showMessageDialog(
        this,
        scrollPane,
        "E-Commerce Agent Report",
        javax.swing.JOptionPane.INFORMATION_MESSAGE
);

}

private void fetchJiraBugs() {

    StringBuilder result = new StringBuilder();

    result.append("===== JIRA BUG RETRIEVAL & INVESTIGATION =====\n\n");

    String[] jiraIssues = {
        "ABFA-3",
        "ABFA-4",
        "ABFA-5",
        "ABFA-6",
        "ABFA-7",
        "ABFA-8",
        "ABFA-9",
        "ABFA-10",
        "ABFA-1",
        "ABFA-2"
    };

    BugInvestigationAgent agent = new BugInvestigationAgent();

    int completedCount = 0;
    int blockedCount = 0;
    int failedCount = 0;

    for (int i = 0; i < jiraIssues.length; i++) {

        String issueKey = jiraIssues[i];

        result.append("===== TICKET ")
              .append(i + 1)
              .append(": ")
              .append(issueKey)
              .append(" =====\n\n");

        String ticketData = JiraIntegration.getIssue(issueKey);

if (ticketData.startsWith("ERROR:")) {

    result.append("JIRA ERROR:\n");
    result.append(ticketData).append("\n");

    failedCount++;

    result.append("\n--------------------------------\n\n");
    continue;
}

BugTicket ticket =
        JiraIntegration.getIssueAsBugTicket(issueKey);

if (ticket == null) {

    result.append("Ticket conversion failed.\n");
    failedCount++;

    result.append("\n--------------------------------\n\n");
    continue;
}

        result.append("BUG DETAILS:\n");
        result.append("Bug ID: ").append(ticket.getBugId()).append("\n");
        result.append("Title: ").append(ticket.getTitle()).append("\n");
        result.append("Priority: ").append(ticket.getPriority()).append("\n");
        result.append("Affected File: ").append(ticket.getAffectedFile()).append("\n\n");

        String report = agent.investigate(ticket);

        result.append(report);

        if (report.contains("Investigation Status: COMPLETED")) {
            completedCount++;
        } else if (report.contains("Investigation Status: BLOCKED")) {
            blockedCount++;
        } else {
            failedCount++;
        }

        result.append("\n--------------------------------\n\n");
    }

    result.append("\n===== INVESTIGATION SUMMARY =====\n");
    result.append("Total Jira Tickets: ").append(jiraIssues.length).append("\n");
    result.append("Investigations Completed: ").append(completedCount).append("\n");
    result.append("Investigations Blocked: ").append(blockedCount).append("\n");
    result.append("Investigations Failed: ").append(failedCount).append("\n");

    javax.swing.JTextArea textArea =
            new javax.swing.JTextArea(result.toString(), 30, 80);

    textArea.setEditable(false);
    textArea.setLineWrap(true);
    textArea.setWrapStyleWord(true);

    javax.swing.JScrollPane scrollPane =
            new javax.swing.JScrollPane(textArea);

    javax.swing.JOptionPane.showMessageDialog(
            this,
            scrollPane,
            "Jira Bug Investigation Dashboard",
            javax.swing.JOptionPane.INFORMATION_MESSAGE
    );
}


// THIS IS THE FINAL CLASS CLOSING BRACE
}
