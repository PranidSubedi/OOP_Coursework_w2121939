package uk.ac.westminster.it_support_desk.services;

import org.springframework.stereotype.Service;
import uk.ac.westminster.it_support_desk.exceptions.AgentNotFoundException;
import uk.ac.westminster.it_support_desk.exceptions.InvalidInputException;
import uk.ac.westminster.it_support_desk.models.Agent;
import uk.ac.westminster.it_support_desk.repositories.AgentRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class AgentService {
    private final AgentRepository agentRepository;

    public AgentService(AgentRepository agentRepository) {
        this.agentRepository = agentRepository;
    }

    public List<Agent> getAllAgents() {
        return agentRepository.findAll();
    }

    public List<Agent> getAllAvailableAgents() {
        return agentRepository.findAllAvailableAgents();
    }

    public Agent getAgentById(Long id) {
        if (id != null && id > 0) {
            return agentRepository.findById(id)
                    .orElseThrow(() -> new AgentNotFoundException(id));
        } else {
            throw new InvalidInputException();
        }
    }

    public Agent addAgent(Agent agent) {
        if (agent == null ||
                agent.getAgentName() == null ||
                agent.getAgentName().isBlank() ||
                agent.getEmail() == null ||
                agent.getEmail().isBlank() ||
                (agent.getAgentId() != null && //Done to make comparison of null and 0 not possible. Potential Null Pointer Exception.
                        agent.getAgentId() <= 0)) {
            throw new InvalidInputException();
        }
        return agentRepository.save(agent);
    }

    public void deleteAgent(Long id) {
        if (id != null && id > 0) {
            getAgentById(id); // If it doesn't exist, throws error.
            agentRepository.delete(id);
        } else {
            throw new InvalidInputException();
        }
    }

    public List<Agent> findByName (String name){
        return (getAllAgents().stream()
                .filter((agent)->(agent.getAgentName().contains(name)))
                .toList());
    }

    public Agent updateAgent (Agent agent){
        if (agent == null || agent.getAgentId() == null){
            throw new InvalidInputException();
        }
        getAgentById(agent.getAgentId());
        return addAgent(agent);
    }

    public List <String> getSummaries (){
        List<String> allSummaries = new ArrayList<>();

        getAllAgents().stream()
                .forEach((agent) -> allSummaries.add(agent.getSummary()));

        return allSummaries;
    }
}
