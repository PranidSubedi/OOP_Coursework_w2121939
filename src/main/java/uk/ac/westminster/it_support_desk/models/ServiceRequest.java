package uk.ac.westminster.it_support_desk.models;

import java.time.LocalDateTime;

public class ServiceRequest extends SupportRequest{

    private String serviceType;

    public ServiceRequest() {}

    public ServiceRequest(Long supportRequestId,
                          boolean openStatus,
                          String title,
                          String description,
                          LocalDateTime slaDeadline,
                          Long customerID,
                          Long agentId,
                          String priority,
                          String serviceType) {
        super(supportRequestId, openStatus, title, description, slaDeadline, customerID, agentId, priority);
        this.serviceType = serviceType;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    @Override
    public String getEstimatedSlaDeadline() {
        return "Assuming the priority of an incident is MEDIUM. The SLA deadline will be approximately : " +
                LocalDateTime.now().plusHours(12);
    }
}
