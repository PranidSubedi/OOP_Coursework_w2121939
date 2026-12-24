package uk.ac.westminster.it_support_desk.repositories;

import uk.ac.westminster.it_support_desk.models.SupportRequest;

import java.util.List;
import java.util.Optional;

public interface SupportRequestRepository
        extends CrudStore <SupportRequest, Long> {
    List<SupportRequest> findAllOpenSupportRequests();
}
