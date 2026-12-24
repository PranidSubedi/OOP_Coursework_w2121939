package uk.ac.westminster.it_support_desk.services;

import org.springframework.stereotype.Service;
import uk.ac.westminster.it_support_desk.exceptions.CannotAlterClosedRequestException;
import uk.ac.westminster.it_support_desk.exceptions.InvalidInputException;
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

    public SupportRequestService(SupportRequestRepository supportRequestRepository,
                                 SLARule slaRule) {
        this.supportRequestRepository = supportRequestRepository;
        this.slaRule = slaRule;
    }

    //Business Logic 1: Closed Request cannot be changed or reassigned
    //Business Logic 2: Unavailable agent cannot be assigned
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
        if (supportRequest == null ||
                supportRequest.getTitle() == null ||
                supportRequest.getTitle().isBlank() ||
                supportRequest.getPriority() == null ||
                !( List.of("HIGH", "CRITICAL", "MEDIUM", "LOW")
                        .contains(supportRequest.getPriority().toUpperCase()) ) ||
                (supportRequest.getSupportRequestId() != null && //Done to make comparison of null and 0 not possible. Potential Null Pointer Exception.
                        supportRequest.getSupportRequestId() <= 0)) {
            throw new InvalidInputException();
        }
        LocalDateTime deadline = slaRule.calculateDeadline(supportRequest.getPriority());
        supportRequest.setSlaDeadline(deadline);
        return supportRequestRepository.save(supportRequest);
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
        SupportRequest existingRequest =
                getRequestById(supportRequest.getSupportRequestId());
        if (!existingRequest.isOpenStatus()) {
            throw new CannotAlterClosedRequestException();
        }
        supportRequest.setSlaDeadline(existingRequest.getSlaDeadline());
        supportRequest.setSupportRequestId(existingRequest.getSupportRequestId());
        return supportRequestRepository.save(supportRequest);
    }
}



