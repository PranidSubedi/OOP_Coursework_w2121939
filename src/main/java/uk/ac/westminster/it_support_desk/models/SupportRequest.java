package uk.ac.westminster.it_support_desk.models;

public abstract class SupportRequest {

    private Long supportRequestId;
    private boolean openStatus;

    public SupportRequest() {}

    public SupportRequest(Long supportRequestId, boolean openStatus) {
        this.supportRequestId = supportRequestId;
        this.openStatus = openStatus;
    }

    public Long getSupportRequestId() {
        return supportRequestId;
    }

    public void setSupportRequestId(Long supportRequestId) {
        this.supportRequestId = supportRequestId;
    }

    public boolean isOpenStatus() {
        return openStatus;
    }

    public void setOpenStatus(boolean openStatus) {
        this.openStatus = openStatus;
    }
}
