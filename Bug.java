
public class Bug {

    private String bugId;
    private String title;
    private String description;
    private String reproductionSteps;
    private String status;

    public Bug(String bugId, String title, String description,
               String reproductionSteps) {

        this.bugId = bugId;
        this.title = title;
        this.description = description;
        this.reproductionSteps = reproductionSteps;
        this.status = "Open";
    }

    public String getBugId() {
        return bugId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getReproductionSteps() {
        return reproductionSteps;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toString() {
        return "Bug ID: " + bugId +
               "\nTitle: " + title +
               "\nDescription: " + description +
               "\nReproduction Steps: " + reproductionSteps +
               "\nStatus: " + status;
    }
}
