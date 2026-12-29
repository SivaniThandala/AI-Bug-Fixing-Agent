
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JiraIntegration {

    private static final String JIRA_URL =
            "https://bug-fixing-agent.atlassian.net";

    private static String extractField(String json, String field) {

        Pattern pattern = Pattern.compile(
                "\"" + Pattern.quote(field)
                + "\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\""
        );

        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return matcher.group(1)
                    .replace("\\n", "\n")
                    .replace("\\\"", "\"")
                    .replace("\\\\", "\\");
        }

        return "Not available";
    }

    
private static String extractDescription(String json) {

    int start = json.indexOf("\"description\":");

    if (start == -1) {
        return "No description available.";
    }

    int end = json.indexOf(",\"timetracking\"", start);

    if (end == -1) {
        end = json.length();
    }

    String descriptionJson = json.substring(start, end);

    Pattern pattern = Pattern.compile(
            "\"text\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\""
    );

    Matcher matcher = pattern.matcher(descriptionJson);

    StringBuilder description = new StringBuilder();

    while (matcher.find()) {

        String text = matcher.group(1)
                .replace("\\n", "\n")
                .replace("\\\"", "\"")
                .replace("\\\\", "\\");

        if (description.length() > 0) {
            description.append("\n");
        }

        description.append(text);
    }

    return description.length() == 0
            ? "No description available."
            : description.toString();
}

    public static String getIssue(String issueKey) {

        try {

            String email = System.getenv("ATLASSIAN_EMAIL");
            String token = System.getenv("ATLASSIAN_API_TOKEN");

            if (email == null || token == null) {
                return "ERROR: Jira credentials are not configured.";
            }

            String credentials = email + ":" + token;

            String encodedCredentials = Base64.getEncoder()
                    .encodeToString(
                            credentials.getBytes(StandardCharsets.UTF_8)
                    );

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(
                            JIRA_URL + "/rest/api/3/issue/" + issueKey
                    ))
                    .header("Authorization",
                            "Basic " + encodedCredentials)
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() != 200) {
    return "ERROR: Jira HTTP "
            + response.statusCode()
            + "\nResponse: " + response.body();
}

            String json = response.body();

            String summary = extractField(json, "summary");
            String status = "Not available";

Pattern statusPattern = Pattern.compile(
        "\"status\"\\s*:\\s*\\{[^}]*\"name\"\\s*:\\s*\"([^\"]+)\""
);

Matcher statusMatcher = statusPattern.matcher(json);

if (statusMatcher.find()) {
    status = statusMatcher.group(1);
}

            String description = extractDescription(json);

            String priority = "Not available";

            Pattern priorityPattern = Pattern.compile(
                    "\"priority\"\\s*:\\s*\\{[^}]*\"name\"\\s*:\\s*\"([^\"]+)\""
            );

            Matcher priorityMatcher =
                    priorityPattern.matcher(json);

            if (priorityMatcher.find()) {
                priority = priorityMatcher.group(1);
            }

            StringBuilder result = new StringBuilder();

            result.append("JIRA ISSUE: ").append(issueKey);
            result.append("\n================================\n");

            result.append("Summary: ").append(summary).append("\n");
            result.append("Priority: ").append(priority).append("\n");
            result.append("Status: ").append(status).append("\n");

            result.append("\nDESCRIPTION AND REPRODUCTION DETAILS\n");
            result.append("--------------------------------\n");
            result.append(description);

            result.append("\n\nJira ticket retrieved successfully.");

            return result.toString();

        } catch (Exception e) {

            return "ERROR: " + e.getMessage();
        }
    }


public static String moveIssueToDone(String issueKey) {

    try {
        String email = System.getenv("ATLASSIAN_EMAIL");
        String token = System.getenv("ATLASSIAN_API_TOKEN");

        if (email == null || token == null
                || email.isBlank() || token.isBlank()) {
            return "ERROR: Jira credentials are not configured.";
        }

        String credentials = email + ":" + token;

        String encodedCredentials = Base64.getEncoder()
                .encodeToString(
                        credentials.getBytes(StandardCharsets.UTF_8)
                );

        HttpClient client = HttpClient.newHttpClient();

        // STEP 1: Check current Jira issue status
        HttpRequest statusRequest = HttpRequest.newBuilder()
                .uri(URI.create(
                        JIRA_URL + "/rest/api/3/issue/"
                        + issueKey + "?fields=status"
                ))
                .header("Authorization", "Basic " + encodedCredentials)
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> statusResponse = client.send(
                statusRequest,
                HttpResponse.BodyHandlers.ofString()
        );

        if (statusResponse.statusCode() != 200) {
            return "Unable to retrieve " + issueKey
                    + ". HTTP Status: " + statusResponse.statusCode()
                    + "\n" + statusResponse.body();
        }

        java.util.regex.Matcher statusMatcher =
                java.util.regex.Pattern.compile(
                    "\"status\"\\s*:\\s*\\{.*?\"name\"\\s*:\\s*\"([^\"]+)\"",
                    java.util.regex.Pattern.DOTALL
                ).matcher(statusResponse.body());

        if (!statusMatcher.find()) {
            return "Unable to identify current status for " + issueKey;
        }

        String currentStatus = statusMatcher.group(1);

        if ("Done".equalsIgnoreCase(currentStatus)) {
            return issueKey + " is already Done in Jira.";
        }

        // STEP 2: Retrieve available Jira transitions
        HttpRequest transitionRequest = HttpRequest.newBuilder()
                .uri(URI.create(
                        JIRA_URL + "/rest/api/3/issue/"
                        + issueKey + "/transitions"
                ))
                .header("Authorization", "Basic " + encodedCredentials)
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> transitionResponse = client.send(
                transitionRequest,
                HttpResponse.BodyHandlers.ofString()
        );

        if (transitionResponse.statusCode() != 200) {
            return "Unable to retrieve transitions for " + issueKey
                    + ". HTTP Status: " + transitionResponse.statusCode()
                    + "\n" + transitionResponse.body();
        }

        java.util.regex.Matcher transitionMatcher =
                java.util.regex.Pattern.compile(
                    "\"id\"\\s*:\\s*\"?(\\d+)\"?\\s*,?\\s*\"name\"\\s*:\\s*\"[^\"]+\"\\s*,?\\s*\"to\"\\s*:\\s*\\{[^}]*?\"name\"\\s*:\\s*\"Done\"",
                    java.util.regex.Pattern.DOTALL
                ).matcher(transitionResponse.body());

        if (!transitionMatcher.find()) {
            return issueKey + ": No available transition to Done. "
                    + "Current status: " + currentStatus;
        }

        String transitionId = transitionMatcher.group(1);

        // STEP 3: Move issue to Done
        String json = "{\"transition\":{\"id\":\""
                + transitionId + "\"}}";

        HttpRequest updateRequest = HttpRequest.newBuilder()
                .uri(URI.create(
                        JIRA_URL + "/rest/api/3/issue/"
                        + issueKey + "/transitions"
                ))
                .header("Authorization", "Basic " + encodedCredentials)
                .header("Accept", "application/json")
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> updateResponse = client.send(
                updateRequest,
                HttpResponse.BodyHandlers.ofString()
        );

        if (updateResponse.statusCode() == 204) {
            return issueKey + " successfully moved to Done.";
        }

        return "Unable to update " + issueKey
                + ". HTTP Status: " + updateResponse.statusCode()
                + "\n" + updateResponse.body();

    } catch (Exception e) {
        return "ERROR updating " + issueKey + ": " + e.getMessage();
    }
}


public static BugTicket getIssueAsBugTicket(String issueKey) {

    String ticketData = getIssue(issueKey);

    if (ticketData.startsWith("ERROR:")) {
        return null;
    }

    String bugId = extractSection(
            ticketData, "Bug ID:", "Module:"
    );

    String title = extractSection(
            ticketData, "Summary:", "\nPriority:"
    );

    String priority = extractSection(
            ticketData, "Priority:", "\nStatus:"
    );

    String module = extractSection(
            ticketData, "Module:", "Priority:", "Description:"
    );

    String description = extractSection(
            ticketData, "Description:",
            "Reproduction Steps:", "Steps to Reproduce:"
    );

    String steps = extractSection(
            ticketData, "Reproduction Steps:",
            "Steps to Reproduce:", "Expected Result:"
    );

    if (steps.isEmpty()) {
        steps = extractSection(
                ticketData, "Steps to Reproduce:",
                "Expected Result:"
        );
    }

    String expected = extractSection(
            ticketData, "Expected Result:", "Actual Result:"
    );

    String actual = extractSection(
            ticketData, "Actual Result:",
            "Affected File:", "Implementation Status:",
            "Proposed Fix:", "Developer Review:", "Note:"
    );

    String affectedFile = extractSection(
            ticketData, "Affected File:", "Status:"
    );

if (affectedFile.isEmpty()) {

    if ("BUG-101".equals(bugId)) {
        affectedFile = "sample-app/src/LoginApp.java";
    }

    else if ("BUG-109".equals(bugId)
            || "BUG-110".equals(bugId)) {
        affectedFile = "sample-app/ecommerce-app/src/Cart.java";
    }
}


    String status = extractSection(
            ticketData, "\nStatus:", "\nDESCRIPTION"
    );

    return new BugTicket(
            bugId,
            title,
            priority,
            module,
            description,
            steps,
            expected,
            actual,
            affectedFile,
            status
    );
}

private static String extractSection(
        String content,
        String startLabel,
        String... endLabels) {

    int start = content.indexOf(startLabel);

    if (start == -1) {
        return "";
    }

    start += startLabel.length();

    int end = content.length();

    for (String label : endLabels) {

        int position = content.indexOf(label, start);

        if (position != -1 && position < end) {
            end = position;
        }
    }

    return content.substring(start, end).trim();
}


private static String extractBetween(
        String content,
        String startLabel,
        String endLabel) {

    int start = content.indexOf(startLabel);

    if (start == -1) {
        return "";
    }

    start += startLabel.length();

    int end = content.indexOf(endLabel, start);

    if (end == -1) {
        return content.substring(start).trim();
    }

    return content.substring(start, end).trim();
}


public static void main(String[] args) {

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

    for (String issueKey : jiraIssues) {

        System.out.println("\n========================================");
        System.out.println("PROCESSING JIRA ISSUE: " + issueKey);
        System.out.println("========================================\n");

        BugTicket ticket = getIssueAsBugTicket(issueKey);

        if (ticket == null) {
            System.out.println("Unable to retrieve or convert Jira ticket.");
            continue;
        }

        System.out.println("Bug ID: " + ticket.getBugId());
        System.out.println("Title: " + ticket.getTitle());
        System.out.println("Priority: " + ticket.getPriority());
        System.out.println("Affected File: " + ticket.getAffectedFile());

        String investigationReport = agent.investigate(ticket);

System.out.println("\n" + investigationReport);

if (investigationReport.contains("Investigation Status: COMPLETED")) {
    completedCount++;
}
else if (investigationReport.contains("Investigation Status: BLOCKED")) {
    blockedCount++;
}
else {
    failedCount++;
}
    }

    System.out.println("\n===== INVESTIGATION SUMMARY =====");

System.out.println("Total Jira Tickets: " + jiraIssues.length);
System.out.println("Investigations Completed: " + completedCount);
System.out.println("Investigations Blocked: " + blockedCount);
System.out.println("Investigations Failed: " + failedCount);

System.out.println("\n===== ALL JIRA TICKET INVESTIGATIONS PROCESSED =====");
}

}
