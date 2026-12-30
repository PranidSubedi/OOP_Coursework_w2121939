package uk.ac.westminster.it_support_desk.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class SupportRequest {

    private Long supportRequestId;
    private boolean openStatus;
    private String title;
    private String description;
    private LocalDateTime slaDeadline;
    private Long customerID;
    private Long agentId;
    private String priority;
    private List<Note> notes = new ArrayList<>();

    public SupportRequest(Long supportRequestId,
                          boolean openStatus,
                          String title,
                          String description,
                          LocalDateTime slaDeadline,
                          Long customerID,
                          Long agentId,
                          String priority) {
        this.supportRequestId = supportRequestId;
        this.openStatus = openStatus;
        this.title = title;
        this.description = description;
        this.slaDeadline = slaDeadline;
        this.customerID = customerID;
        this.agentId = agentId;
        this.priority = priority;
    }

    public SupportRequest() {}

    public Long getSupportRequestId() {
        return supportRequestId;
    }

    public void setSupportRequestId(Long supportRequestId) {
       if (supportRequestId == null || supportRequestId >= 0){
        this.supportRequestId = supportRequestId;}
       else {
           throw new IllegalArgumentException("Negative id is not allowed");
       }
    }

    public boolean isOpenStatus() {
        return openStatus;
    }

    public void setOpenStatus(boolean openStatus) {
        this.openStatus = openStatus;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getSlaDeadline() {
        return slaDeadline;
    }

    public void setSlaDeadline(LocalDateTime slaDeadline) {
        this.slaDeadline = slaDeadline;
    }

    public Long getCustomerID() {
        return customerID;
    }

    public void setCustomerID(Long customerID) {
        if (customerID == null || customerID >= 0){
            this.customerID = customerID;}
        else {
            throw new IllegalArgumentException("Negative id is not allowed");
        }
    }

    public Long getAgentId() {
        return agentId;
    }

    public void setAgentId(Long agentId) {
        if (agentId == null || agentId >= 0){
            this.agentId = agentId;}
        else {
            throw new IllegalArgumentException("Negative id is not allowed");
        }
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        if (priority != null && List.of("HIGH", "CRITICAL", "MEDIUM", "LOW").contains(priority.toUpperCase())){
        this.priority = priority;}
        else{
            throw new IllegalArgumentException("Priority can only be HIGH, CRITICAL, MEDIUM, LOW");
        }
    }

    public List<Note> getNotes() {
        return notes;
    }

    public void addNotes(Note note) {
        notes.add(note);
    }

    public abstract String getEstimatedSlaDeadline();

}
