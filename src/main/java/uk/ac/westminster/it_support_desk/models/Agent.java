package uk.ac.westminster.it_support_desk.models;

public class Agent {
    private Long agentId;
    private String agentName;
    private String email;
    private boolean availabilityStatus;

    public Agent(Long agentId, String agentName, String email, boolean availabilityStatus) {
        this.agentId = agentId;
        this.agentName = agentName;
        this.email = email;
        this.availabilityStatus = availabilityStatus;
    }

    public Agent() {
    }

    public Long getAgentId() {
        return agentId;
    }

    public void setAgentId(Long agentId) {

        if (agentId == null || agentId >= 0) {
            this.agentId = agentId;
        } else {
            throw new IllegalArgumentException("Negative id is not allowed");
        }
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(boolean availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    /*
        public Agent(Long agentId, String agentName, String email, boolean availabilityStatus) {
        this.agentId = agentId;
        this.agentName = agentName;
        this.email = email;
        this.availabilityStatus = availabilityStatus;
    }
     */
    public String getSummary() {
        if (isAvailabilityStatus()) {
            return "Agent Id: " + getAgentId()
                    + ", Agent Name: " + getAgentName()
                    + ", Email: " + getEmail()
                    + ", IsAvailable: Yes ";
        } else {
            return "Agent Id: " + getAgentId()
                    + ", Agent Name: " + getAgentName()
                    + ", Email: " + getEmail()
                    + ", IsAvailable: No ";
        }
    }
}
