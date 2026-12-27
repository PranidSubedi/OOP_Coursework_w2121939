package uk.ac.westminster.it_support_desk.models;

import java.time.LocalDateTime;

public class Incident extends SupportRequest {

    private String affectedSystem;
    private int noOfAffectedUsers;
    private String impactType;

    public Incident(Long supportRequestId,
                    boolean openStatus,
                    String title,
                    String description,
                    LocalDateTime slaDeadline,
                    Long customerID,
                    Long agentId,
                    String priority,
                    String affectedSystem,
                    int noOfAffectedUsers,
                    String impactType) {
        super(supportRequestId, openStatus, title, description, slaDeadline, customerID, agentId, priority);
        this.affectedSystem = affectedSystem;
        this.noOfAffectedUsers = noOfAffectedUsers;
        this.impactType = impactType;
    }

    public Incident() {
    }

    public String getAffectedSystem() {
        return affectedSystem;
    }

    public void setAffectedSystem(String affectedSystem) {
        this.affectedSystem = affectedSystem;
    }

    public int getNoOfAffectedUsers() {
        return noOfAffectedUsers;
    }

    public void setNoOfAffectedUsers(int noOfAffectedUsers) {
        this.noOfAffectedUsers = noOfAffectedUsers;
    }

    public String getImpactType() {
        return impactType;
    }

    public void setImpactType(String impactType) {
        this.impactType = impactType;
    }

    @Override
    public String getEstimatedSlaDeadline() {
        return "Assuming the priority of an incident is CRITICAL. The SLA deadline will be approximately : " +
                LocalDateTime.now().plusHours(2);
    }
}
