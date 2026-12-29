
public class BugTicket {

    private String bugId;
    private String title;
    private String priority;
    private String module;
    private String description;
    private String reproductionSteps;
    private String expectedResult;
    private String actualResult;
    private String affectedFile;
    private String status;

    public BugTicket(
            String bugId,
            String title,
            String priority,
            String module,
            String description,
            String reproductionSteps,
            String expectedResult,
            String actualResult,
            String affectedFile,
            String status) {

        this.bugId = bugId;
        this.title = title;
        this.priority = priority;
        this.module = module;
        this.description = description;
        this.reproductionSteps = reproductionSteps;
        this.expectedResult = expectedResult;
        this.actualResult = actualResult;
        this.affectedFile = affectedFile;
        this.status = status;
    }

    public String getBugId() {
        return bugId;
    }

    public String getTitle() {
        return title;
    }

    public String getPriority() {
        return priority;
    }

    public String getModule() {
        return module;
    }

    public String getDescription() {
        return description;
    }

    public String getReproductionSteps() {
        return reproductionSteps;
    }

    public String getExpectedResult() {
        return expectedResult;
    }

    public String getActualResult() {
        return actualResult;
    }

    public String getAffectedFile() {
        return affectedFile;
    }

    public String getStatus() {
        return status;
    }
}
