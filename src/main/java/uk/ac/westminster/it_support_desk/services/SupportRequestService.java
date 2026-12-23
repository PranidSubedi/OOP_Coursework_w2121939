package uk.ac.westminster.it_support_desk.services;

import org.springframework.stereotype.Service;
import uk.ac.westminster.it_support_desk.exceptions.RequestNotFoundException;
import uk.ac.westminster.it_support_desk.models.SupportRequest;
import uk.ac.westminster.it_support_desk.repositories.SupportRequestRepository;
import uk.ac.westminster.it_support_desk.services.SLA_VariantRule.SLARule;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SupportRequestService {
    private final SupportRequestRepository supportRequestRepository;
    private final SLARule slaRule;

    public  SupportRequestService(SupportRequestRepository supportRequestRepository,
                                  SLARule slaRule){
        this.supportRequestRepository = supportRequestRepository;
        this.slaRule = slaRule;
    }

    //Business Logic 1: Closed Request cannot be changed or reassigned
    public List<SupportRequest> getAllRequests () {
        return supportRequestRepository.findAllSupportRequests();
    }

    public List<SupportRequest> getAllOpenRequests () {
        return supportRequestRepository.findAllOpenSupportRequests();
    }

    public SupportRequest getRequestById (Long id){
        return  supportRequestRepository.findSupportRequestById(id)
                .orElseThrow(() -> new RequestNotFoundException(id));
    }

    public SupportRequest addSupportRequest (SupportRequest supportRequest){
        LocalDateTime deadlilne = slaRule.calculateDeadline(supportRequest.getPriority());

    }



}
