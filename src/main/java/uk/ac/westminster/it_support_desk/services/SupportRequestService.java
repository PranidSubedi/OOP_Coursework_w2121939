package uk.ac.westminster.it_support_desk.services;

import org.springframework.stereotype.Service;
import uk.ac.westminster.it_support_desk.exceptions.*;
import uk.ac.westminster.it_support_desk.models.Agent;
import uk.ac.westminster.it_support_desk.models.Note;
import uk.ac.westminster.it_support_desk.models.SupportRequest;
import uk.ac.westminster.it_support_desk.repositories.SupportRequestRepository;
import uk.ac.westminster.it_support_desk.services.SLA_VariantRule.SLARule;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SupportRequestService {
    private final SupportRequestRepository supportRequestRepository;
    private final SLARule slaRule;
    private final AgentService agentService;
    private final PersonalExtensionRule personalExtensionRule;

    public SupportRequestService(SupportRequestRepository supportRequestRepository,
                                 SLARule slaRule,
                                 AgentService agentService,
                                 PersonalExtensionRule personalExtensionRule) {
        this.supportRequestRepository = supportRequestRepository;
        this.slaRule = slaRule;
        this.agentService = agentService;
        this.personalExtensionRule = personalExtensionRule;
    }

    //Business Logic 1: Closed Request cannot be changed or reassigned
    //Business Logic 2: Unavailable agent cannot be assigned
    //Personal Extension Business Rule: One customer cannot have more than three open requests.
    public List<SupportRequest> getAllRequests() {
        return supportRequestRepository.findAll();
    }

    public List<SupportRequest> getAllOpenRequests() {
        return supportRequestRepository.findAllOpenSupportRequests();
    }

    public SupportRequest getRequestById(Long id) {
        if (id != null && id > 0) {
            return supportRequestRepository.findById(id)
                    .orElseThrow(() -> new RequestNotFoundException(id));
        } else {
            throw new InvalidInputException();
        }

    }

    public SupportRequest addSupportRequest(SupportRequest supportRequest) {
        //Input Validation
        if (supportRequest == null ||
                supportRequest.getTitle() == null ||
                supportRequest.getTitle().isBlank() ||
                supportRequest.getPriority() == null ||
                !(List.of("HIGH", "CRITICAL", "MEDIUM", "LOW")
                        .contains(supportRequest.getPriority().toUpperCase())) ||
                (supportRequest.getSupportRequestId() != null && //Done to make comparison of null and 0 not possible. Potential Null Pointer Exception.
                        supportRequest.getSupportRequestId() <= 0)) {
            throw new InvalidInputException();
        }

        // Checking if agents are available or not (BR-2)
        List<Agent> availableAgents = agentService.getAllAvailableAgents();
        List<Long> idsOfAvailableAgents = availableAgents.stream().map((agent) -> (agent.getAgentId())).toList();
        if (idsOfAvailableAgents.contains(supportRequest.getAgentId())) {

            //Checking if customer has three or less than three requests (Personal Extension Request)
            boolean hasThreeOpenRequest = personalExtensionRule.hasThreeOpenRequests(getAllOpenRequests(),
                    supportRequest.getCustomerID(),
                    supportRequest.getSupportRequestId());
            if (!hasThreeOpenRequest) {
                LocalDateTime deadline = slaRule.calculateDeadline(supportRequest.getPriority());
                supportRequest.setSlaDeadline(deadline);
                return supportRequestRepository.save(supportRequest);
            } else {
                throw new CannotHaveMoreThanThreeRequestsException(supportRequest.getCustomerID());
            }
        } else {
            throw new UnavailableAgentException(supportRequest.getAgentId());
        }
    }

    public void deleteSupportRequest(Long id) {
        if (id != null && id > 0) {
            getRequestById(id); // If it doesn't exist, throws error.
            supportRequestRepository.delete(id);
        } else {
            throw new InvalidInputException();
        }
    }

    public List<SupportRequest> findByTitle(String title) {
        return (supportRequestRepository.findAll()
                .stream()
                .filter((request) -> (request.getTitle().contains(title)))
                .toList());
    }

    public SupportRequest updateSupportRequest(SupportRequest supportRequest) {
        //Input Validation
        if (supportRequest == null ||
                supportRequest.getTitle() == null ||
                supportRequest.getTitle().isBlank() ||
                supportRequest.getPriority() == null ||
                !(List.of("HIGH", "CRITICAL", "MEDIUM", "LOW")
                        .contains(supportRequest.getPriority().toUpperCase())) ||
                (supportRequest.getSupportRequestId() == null ||
                        supportRequest.getSupportRequestId() <= 0)) {
            throw new InvalidInputException();
        }
        //Checking if the request is open or not (BR-1)
        SupportRequest existingRequest =
                getRequestById(supportRequest.getSupportRequestId());

        if (!existingRequest.isOpenStatus()){
            throw new CannotAlterClosedRequestException();
        }

        //Checking if customer with 3 requests are being assigned new requests using update function (Personal Extension Rule)

        boolean hasThreeOpenRequest = personalExtensionRule.hasThreeOpenRequests(getAllOpenRequests(),
                supportRequest.getCustomerID(),
                supportRequest.getSupportRequestId());
        if (supportRequest.isOpenStatus() && //If the inputted customer is closed, aka the request is being closed, it will allow it.
                hasThreeOpenRequest) {
            throw new CannotHaveMoreThanThreeRequestsException(supportRequest.getCustomerID());
        }

        //Checking if the agent mentioned is available or not (BR-2)
        List<Agent> availableAgents = agentService.getAllAvailableAgents();
        List<Long> idsOfAvailableAgents = availableAgents.stream().map((agent) -> (agent.getAgentId())).toList();
        if (idsOfAvailableAgents.contains(supportRequest.getAgentId())) {
            supportRequest.setSupportRequestId(existingRequest.getSupportRequestId());

            if (supportRequest.getPriority().equals(existingRequest.getPriority())) {
                //Not allowing to alter deadline just for a simple update
                supportRequest.setSlaDeadline(existingRequest.getSlaDeadline());
            } else {
                //If priority is changed then deadline should be recalculated.
                LocalDateTime deadline = slaRule.calculateDeadline(supportRequest.getPriority());
                supportRequest.setSlaDeadline(deadline);
            }
            return supportRequestRepository.save(supportRequest);
        } else {
            throw new UnavailableAgentException(supportRequest.getAgentId());
        }
    }

    public List<Note> getNotesOfSpecificRequest(Long id) {
        SupportRequest specificRequest = getRequestById(id);
        return specificRequest.getNotes();
    }

    public String getEstimateSlaDeadline (SupportRequest supportRequest){
         return supportRequest.getEstimatedSlaDeadline();
    }

    public String canThisCustomerMakeARequestOfThisId (Long customerId, Long supportRequestId){
        if (customerId == null || customerId <= 0) {
            throw new InvalidInputException();
        }
        if (personalExtensionRule.hasThreeOpenRequests(getAllOpenRequests(), customerId, supportRequestId)){
            return "No. This user cannot make another request";
        }
        else {
            return "Yes. This user can make another request";
        }
    }
}



