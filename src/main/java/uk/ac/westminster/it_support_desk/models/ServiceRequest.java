package uk.ac.westminster.it_support_desk.models;

public class ServiceRequest extends SupportRequest{

    private String serviceType;

    public ServiceRequest() {}

    public ServiceRequest(Long supportRequestId, boolean openStatus, String serviceType) {
        super(supportRequestId, openStatus);
        this.serviceType = serviceType;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }
}
