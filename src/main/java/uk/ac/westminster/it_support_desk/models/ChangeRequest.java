package uk.ac.westminster.it_support_desk.models;

import java.time.LocalDateTime;

public class ChangeRequest extends SupportRequest{

    private String changeType;
    private String changedFrom;

    public ChangeRequest() {}

    public ChangeRequest(Long supportRequestId,
                         boolean openStatus,
                         String title,
                         String description,
                         LocalDateTime slaDeadline,
                         Long customerID,
                         Long agentId,
                         String priority,
                         String changeType,
                         String changedFrom) {
        super(supportRequestId, openStatus, title, description, slaDeadline, customerID, agentId, priority);
        this.changeType = changeType;
        this.changedFrom = changedFrom;
    }

    public String getChangeType() {
        return changeType;
    }

    public void setChangeType(String changeType) {
        this.changeType = changeType;
    }

    public String getChangedFrom() {
        return changedFrom;
    }

    public void setChangedFrom(String changedFrom) {
        this.changedFrom = changedFrom;
    }

    @Override
    public String getEstimatedSlaDeadline() {
        return "Assuming the priority of an incident is LOW. The SLA deadline will be approximately : " +
                LocalDateTime.now().plusHours(24);
    }
}
