package uk.ac.westminster.it_support_desk.repositories;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.it_support_desk.models.ChangeRequest;
import uk.ac.westminster.it_support_desk.models.Incident;
import uk.ac.westminster.it_support_desk.models.ServiceRequest;
import uk.ac.westminster.it_support_desk.models.SupportRequest;

import java.time.LocalDateTime;
import java.util.*;

@Repository
public class InMemorySupportRequestRepository implements SupportRequestRepository{

    private final Map<Long, SupportRequest> supportRequestStore = new HashMap<>();
    private long nextId = 1L;

    public InMemorySupportRequestRepository() {

            save(new Incident(
                    null, true,
                    "Cannot access company email",
                    "User cannot log in to their company email account.",
                    LocalDateTime.now().plusHours(4),
                    1L, 1L,
                    "HIGH",
                    "Email Server", 5, "Medium"
            ));

            save(new Incident(
                    null, true,
                    "Network connectivity issue",
                    "Several employees are experiencing network disconnections.",
                    LocalDateTime.now().plusHours(2),
                    2L, 2L,
                    "CRITICAL",
                    "Office Network", 15, "High"
            ));

            save(new ServiceRequest(
                    null, true,
                    "Software installation",
                    "Customer requires installation of Microsoft Office.",
                    LocalDateTime.now().plusDays(2),
                    3L, null,
                    "LOW",
                    "Software Installation"
            ));

            save(new ServiceRequest(
                    null, true,
                    "New user account",
                    "A new employee requires access to company systems.",
                    LocalDateTime.now().plusDays(1),
                    4L, null,
                    "MEDIUM",
                    "User Account Creation"
            ));

            save(new ChangeRequest(
                    null, true,
                    "Operating system upgrade",
                    "Request to upgrade workstations to the latest supported operating system.",
                    LocalDateTime.now().plusDays(5),
                    5L, 1L,
                    "MEDIUM",
                    "Software Upgrade", "Windows 10"
            ));

    }

    @Override
    public List<SupportRequest> findAll() {
        return new ArrayList<>(supportRequestStore.values());
    }

    @Override
    public List<SupportRequest> findAllOpenSupportRequests() {
        List<SupportRequest> allSupportRequests = findAll();
        return allSupportRequests.stream()
                .filter((supportRequest)->(supportRequest.isOpenStatus()))
                .toList();
    }

    @Override
    public Optional<SupportRequest> findById(Long id) {
        return Optional.ofNullable(supportRequestStore.get(id));
    }


    @Override
    public SupportRequest save(SupportRequest supportRequest) {
        if (supportRequest.getSupportRequestId() == null){
            supportRequest.setSupportRequestId(nextId);
            nextId++;
        }
        //If there is duplicate id, old id will be replaced.
        supportRequestStore.put(supportRequest.getSupportRequestId(),supportRequest);
        return supportRequest;
    }

    @Override
    public void delete(Long id) {
        supportRequestStore.remove(id);
    }
}
