package uk.ac.westminster.it_support_desk.services;

import uk.ac.westminster.it_support_desk.repositories.AgentRepository;

public class AgentService {
    private final AgentRepository agentRepository;

    public AgentService (AgentRepository agentRepository){
        this.agentRepository = agentRepository;
    }

}
