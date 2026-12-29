
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BugTicketReader {

    public BugTicket readTicket(String fileName) {

        Path filePath = Path.of("bug-reports", fileName);

        try {

            String content = Files.readString(filePath);

            String bugId = extractValue(content, "BUG ID:");
            String title = extractValue(content, "TITLE:");
            String priority = extractValue(content, "PRIORITY:");
            String module = extractValue(content, "MODULE:");
            String description = extractSection(content, "DESCRIPTION:", "REPRODUCTION STEPS:");
            String steps = extractSection(content, "REPRODUCTION STEPS:", "EXPECTED RESULT:");
            String expected = extractSection(content, "EXPECTED RESULT:", "ACTUAL RESULT:");
            String actual = extractSection(content, "ACTUAL RESULT:", "AFFECTED FILE:");
            String affectedFile = extractValue(content, "AFFECTED FILE:");
            String status = extractValue(content, "STATUS:");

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

        } catch (IOException e) {

            System.out.println("Unable to read bug ticket: " + e.getMessage());
            return null;
        }
    }

    private String extractValue(String content, String label) {

    String[] lines = content.split("\\R");

    for (int i = 0; i < lines.length; i++) {

        if (lines[i].startsWith(label)) {

            String value = lines[i].substring(label.length()).trim();

            if (!value.isEmpty()) {
                return value;
            }

            for (int j = i + 1; j < lines.length; j++) {

                if (!lines[j].trim().isEmpty()) {
                    return lines[j].trim();
                }
            }
        }
    }

    return "";
}

    private String extractSection(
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
}
