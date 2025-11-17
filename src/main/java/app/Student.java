package app;

public class Student {
    private int id;
    private String name;
    private String projectTitle;
    private String submissionDate;
    private String status;

    public Student(int id, String name, String projectTitle, String submissionDate, String status) {
        this.id = id;
        this.name = name;
        this.projectTitle = projectTitle;
        this.submissionDate = submissionDate;
        this.status = status;
    }

    public Student(String name, String projectTitle, String submissionDate, String status) {
        this(0, name, projectTitle, submissionDate, status);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getProjectTitle() { return projectTitle; }
    public void setProjectTitle(String projectTitle) { this.projectTitle = projectTitle; }

    public String getSubmissionDate() { return submissionDate; }
    public void setSubmissionDate(String submissionDate) { this.submissionDate = submissionDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
