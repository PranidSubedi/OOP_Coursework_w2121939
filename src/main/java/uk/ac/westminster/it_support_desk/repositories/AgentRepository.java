package uk.ac.westminster.it_support_desk.repositories;

import uk.ac.westminster.it_support_desk.models.Agent;

import java.util.List;
import java.util.Optional;

public interface AgentRepository {
    List<Agent> findAllAgents();
    Optional<Agent> findAgentById(Long id);
    Agent saveAgent (Agent agent);
    void deleteAgent (Long id);
}
