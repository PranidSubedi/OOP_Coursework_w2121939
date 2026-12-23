package uk.ac.westminster.it_support_desk.repositories;

import uk.ac.westminster.it_support_desk.models.SupportRequest;

import java.util.List;
import java.util.Optional;

public interface SupportRequestRepository {
    List<SupportRequest> findAllSupportRequests();
    List<SupportRequest> findAllOpenSupportRequests();
    Optional<SupportRequest> findSupportRequestById(Long id);
    SupportRequest saveSupportRequest (SupportRequest supportRequest);
    void deleteSupportRequest(Long id);
}
