package uk.ac.westminster.it_support_desk.repositories;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.it_support_desk.models.*;

import java.time.LocalDateTime;
import java.util.*;

@Repository
public class InMemorySupportRequestRepository implements SupportRequestRepository {

    private final Map<Long, SupportRequest> supportRequestStore = new HashMap<>();
    private long nextId = 1L;

    public InMemorySupportRequestRepository() {

        Incident incident1 = new Incident(
                null, true,
                "Cannot access company email",
                "User cannot log in to their company email account.",
                LocalDateTime.now().plusHours(4),
                1L, 1L,
                "HIGH",
                "Email Server", 5, "Medium"
        );
        incident1.addNotes(new Note(null, "User reported being unable to access their email.", "James Wilson", 1L));
        incident1.addNotes(new Note(null, "Initial investigation of the email server has started.", "James Wilson", 1L));
        save(incident1);

        Incident incident2 = new Incident(
                null, true,
                "Network connectivity issue",
                "Several employees are experiencing network disconnections.",
                LocalDateTime.now().plusHours(2),
                2L, 2L,
                "CRITICAL",
                "Office Network", 15, "High"
        );
        incident2.addNotes(new Note(null, "Multiple employees reported intermittent network disconnections.", "Sarah Thompson", 2L));
        incident2.addNotes(new Note(null, "Network infrastructure is being investigated.", "Sarah Thompson", 2L));
        save(incident2);

        ServiceRequest serviceRequest1 = new ServiceRequest(
                null, true,
                "Software installation",
                "Customer requires installation of Microsoft Office.",
                LocalDateTime.now().plusDays(2),
                3L, null,
                "LOW",
                "Software Installation"
        );
        serviceRequest1.addNotes(new Note(null, "Customer requested Microsoft Office installation.", "Customer", 3L));
        serviceRequest1.addNotes(new Note(null, "Installation is awaiting assignment to an agent.", "System Administrator", 3L));
        save(serviceRequest1);

        ServiceRequest serviceRequest2 = new ServiceRequest(
                null, true,
                "New user account",
                "A new employee requires access to company systems.",
                LocalDateTime.now().plusDays(1),
                4L, null,
                "MEDIUM",
                "User Account Creation"
        );
        serviceRequest2.addNotes(new Note(null, "New employee account creation has been requested.", "Customer", 4L));
        serviceRequest2.addNotes(new Note(null, "Waiting for account details and access permissions.", "System Administrator", 4L));
        save(serviceRequest2);

        ChangeRequest changeRequest1 = new ChangeRequest(
                null, true,
                "Operating system upgrade",
                "Request to upgrade workstations to the latest supported operating system.",
                LocalDateTime.now().plusDays(5),
                5L, 1L,
                "MEDIUM",
                "Software Upgrade", "Windows 10"
        );
        changeRequest1.addNotes(new Note(null, "Upgrade request submitted for review.", "James Wilson", 5L));
        changeRequest1.addNotes(new Note(null, "Compatibility checks are required before implementation.", "James Wilson", 5L));
        save(changeRequest1);

    }

    @Override
    public List<SupportRequest> findAll() {
        return new ArrayList<>(supportRequestStore.values());
    }

    @Override
    public List<SupportRequest> findAllOpenSupportRequests() {
        List<SupportRequest> allSupportRequests = findAll();
        return allSupportRequests.stream()
                .filter((supportRequest) -> (supportRequest.isOpenStatus()))
                .toList();
    }

    @Override
    public Optional<SupportRequest> findById(Long id) {
        return Optional.ofNullable(supportRequestStore.get(id));
    }


    @Override
    public SupportRequest save(SupportRequest supportRequest) {
        if (supportRequest.getSupportRequestId() == null) {
            supportRequest.setSupportRequestId(nextId);
            nextId++;
        }
        //If there is duplicate id, old id will be replaced.
        supportRequestStore.put(supportRequest.getSupportRequestId(), supportRequest);
        return supportRequest;
    }

    @Override
    public void delete(Long id) {
        supportRequestStore.remove(id);
    }
}
