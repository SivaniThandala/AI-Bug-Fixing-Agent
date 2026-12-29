
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BugTicketReader {

    public BugTicket readTicket(String fileName) {

        Path filePath = Path.of("bug-reports", fileName);

        try {
            String content = Files.readString(filePath);

            String bugId = extractValue(content, "Bug ID:", "BUG ID:");
            String title = extractValue(content, "Title:", "TITLE:");
            String priority = extractValue(content, "Priority:", "PRIORITY:");
            String module = extractValue(content, "Module:", "MODULE:");

            String description = extractSection(
                content, "Description:", "Reproduction Steps:"
            );

            String steps = extractSection(
                content, "Reproduction Steps:", "Expected Result:"
            );

            String expected = extractSection(
                content, "Expected Result:", "Actual Result:"
            );

            String actual = extractSection(
                content, "Actual Result:", "Affected File:"
            );

            String affectedFile = extractValue(
                content, "Affected File:", "AFFECTED FILE:"
            );

            String status = extractValue(content, "Status:", "STATUS:");

            return new BugTicket(
                bugId, title, priority, module, description, steps,
                expected, actual, affectedFile, status
            );

        } catch (IOException e) {
            System.out.println("Unable to read bug ticket: " + e.getMessage());
            return null;
        }
    }

    
private String extractValue(String content, String... labels) {

    String[] lines = content.split("\\R");

    for (int i = 0; i < lines.length; i++) {

        String trimmed = lines[i].trim();

        for (String label : labels) {

            if (trimmed.toLowerCase().startsWith(
                    label.toLowerCase())) {

                String value = trimmed.substring(label.length()).trim();

                if (!value.isEmpty()) {
                    return value;
                }

                // Read the next non-empty line
                for (int j = i + 1; j < lines.length; j++) {

                    if (!lines[j].trim().isEmpty()) {
                        return lines[j].trim();
                    }
                }
            }
        }
    }

    return "";
}


    private String extractSection(
            String content, String startLabel, String endLabel) {

        String[] lines = content.split("\\R");
        StringBuilder value = new StringBuilder();
        boolean capturing = false;

        for (String line : lines) {

            String trimmed = line.trim();

            if (trimmed.equalsIgnoreCase(startLabel)) {
                capturing = true;
                continue;
            }

            if (capturing && trimmed.equalsIgnoreCase(endLabel)) {
                break;
            }

            if (capturing && !trimmed.isEmpty()) {
                if (value.length() > 0) {
                    value.append("\n");
                }
                value.append(trimmed);
            }
        }

        if (value.length() == 0) {
            return extractValue(content, startLabel);
        }

        return value.toString();
    }
}
