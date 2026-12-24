package uk.ac.westminster.it_support_desk.repositories;

import uk.ac.westminster.it_support_desk.models.Agent;

import java.util.*;

public class InMemoryAgentRepository implements AgentRepository {

    private final Map<Long, Agent> agentStore = new HashMap<>();
    private long nextId = 1L;

    public InMemoryAgentRepository() {
        save(new Agent(null, "James Wilson", "james.wilson@company.com", true));
        save(new Agent(null, "Sarah Thompson", "sarah.thompson@company.com", true));
        save(new Agent(null, "David Brown", "david.brown@company.com", false));
        save(new Agent(null, "Emily Davis", "emily.davis@company.com", true));
        save(new Agent(null, "Michael Taylor", "michael.taylor@company.com", false));

    }

    @Override
    public List<Agent> findAll() {
        return new ArrayList<>(agentStore.values());
    }

    @Override
    public List<Agent> findAllAvailableAgents() {
        List<Agent> allAgents = findAll();
        return allAgents.stream()
                .filter((agent) -> (agent.isAvailabilityStatus()))
                .toList();
    }

    @Override
    public Optional<Agent> findById(Long id) {
        return Optional.ofNullable(agentStore.get(id));
    }

    @Override
    public Agent save(Agent agent) {
        if (agent.getAgentId() == null) {
            agent.setAgentId(nextId);
            nextId++;
        }
        agentStore.put(agent.getAgentId(), agent);
        return agent;
    }

    @Override
    public void delete(Long id) {
        agentStore.remove(id);
    }

}
