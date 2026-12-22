package uk.ac.westminster.it_support_desk.models;

public class Incident extends SupportRequest{

    private String description;

    public Incident() {}

    public Incident(Long supportRequestId, boolean openStatus, String description) {
        super(supportRequestId, openStatus);
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
