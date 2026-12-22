package uk.ac.westminster.it_support_desk.models;

public class ChangeRequest extends SupportRequest{

    private String changeType;
    private String changedFrom;

    public ChangeRequest() {}

    public ChangeRequest(Long supportRequestId, boolean openStatus, String changeType, String changedFrom) {
        super(supportRequestId, openStatus);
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
