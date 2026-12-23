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
}
