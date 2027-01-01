package uk.ac.westminster.it_support_desk.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import uk.ac.westminster.it_support_desk.models.Agent;
import uk.ac.westminster.it_support_desk.services.AgentService;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;

@RequestMapping("/agents")
@RestController
public class AgentController {

    private final AgentService agentService;

    public AgentController(AgentService agentService){
        this.agentService = agentService;
    }

    @Operation (summary = "Retrieve all agents")
    @GetMapping
    public List<Agent> getAgents() {
        return agentService.getAllAgents();
    }

    @Operation (summary = "Retrieve all available agents")
    @GetMapping("/available")
    public List<Agent> getAvailableAgents () {
        return agentService.getAllAvailableAgents();
    }

    @Operation (summary = "Retrieve agent using their ID")
    @GetMapping ("/{id}")
    public Agent getAgentById (@PathVariable Long id){
        return agentService.getAgentById(id);
    }

    @Operation (summary = "Add an agent")
    @ResponseStatus (HttpStatus.CREATED)
    @PostMapping
    public Agent addAgent (@RequestBody Agent agent){
        return agentService.addAgent(agent);
    }

    @Operation (summary = "Delete an agent using their ID")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteAgent (@PathVariable Long id){
        agentService.deleteAgent(id);
    }

    @Operation (summary = "Search for agents using their name")
    @GetMapping("/search")
    public List<Agent> findByName (@RequestParam String name){
        return agentService.findByName(name);
    }

    @Operation (summary = "Update an existing agent")
    @PutMapping ("/update")
    public Agent updateAgent (@RequestBody Agent agent){
        return agentService.updateAgent(agent);
    }

    @Operation (summary = "Get summaries of all agents")
    @GetMapping ("/summaries")
    public List <String> getSummaries (){
        return agentService.getSummaries();
    }


}
