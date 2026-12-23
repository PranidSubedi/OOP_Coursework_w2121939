package uk.ac.westminster.it_support_desk.models;

public class Agent {
    private long agentId;
    private String agentName;
    private String email;

    public Agent(long agentId, String agentName, String email) {
        this.agentId = agentId;
        this.agentName = agentName;
        this.email = email;
    }

    public Agent() {}

    public long getAgentId() {
        return agentId;
    }

    public void setAgentId(long agentId) {
        this.agentId = agentId;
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
}
