package uk.ac.westminster.it_support_desk.repositories;

import uk.ac.westminster.it_support_desk.models.Agent;

import java.util.List;
import java.util.Optional;

public interface AgentRepository
            extends CrudStore<Agent, Long> {

    List<Agent> findAllAvailableAgents();
}
