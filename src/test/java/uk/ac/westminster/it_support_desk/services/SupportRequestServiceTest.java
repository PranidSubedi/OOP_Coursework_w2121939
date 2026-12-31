package uk.ac.westminster.it_support_desk.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.it_support_desk.exceptions.CannotAlterClosedRequestException;
import uk.ac.westminster.it_support_desk.exceptions.CannotHaveMoreThanThreeRequestsException;
import uk.ac.westminster.it_support_desk.exceptions.RequestNotFoundException;
import uk.ac.westminster.it_support_desk.exceptions.UnavailableAgentException;
import uk.ac.westminster.it_support_desk.models.*;
import uk.ac.westminster.it_support_desk.repositories.AgentRepository;
import uk.ac.westminster.it_support_desk.repositories.SupportRequestRepository;
import uk.ac.westminster.it_support_desk.services.SLA_VariantRule.SLARule;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SupportRequestServiceTest {

    @Mock
    private SupportRequestRepository supportRequestRepository;
    @Mock
    private AgentService agentService;
    @Mock
    private SLARule slaRule;
    @Mock
    private PersonalExtensionRule personalExtensionRule;

    @InjectMocks
    private SupportRequestService supportRequestService;

    private final Agent agent1 = new Agent(3L, "Ramesh", "ramesh@company.com", true);

    private final Agent agent2 = new Agent(2L, "Ramesh", "ramesh@company.com", true);

    private final Incident incident1 = new Incident(
            1L, false,
            "Cannot access company email",
            "User cannot log in to their company email account.",
            LocalDateTime.now().plusHours(4),
            1L, 1L,
            "HIGH",
            "Email Server", 5, "Medium"
    );

    private final Incident testIncident1 = new Incident(
            1L, true,
            "Cannot access company email",
            "User cannot log in to their company email account.",
            LocalDateTime.now().plusHours(4),
            1L, 1L,
            "HIGH",
            "Email Server", 5, "Medium"
    );

    private final Incident testIncident2 = new Incident(
            1L, false,
            "Testing",
            "User cannot log in to their company email account.",
            LocalDateTime.now().plusHours(4),
            1L, 2L,
            "HIGH",
            "Email Server", 5, "Medium"
    );

    private final Incident testIncident3 = new Incident(
            1L, false,
            "Testing",
            "User cannot log in to their company email account.",
            LocalDateTime.now().plusHours(4),
            5L, 2L,
            "HIGH",
            "Email Server", 5, "Medium"
    );

    private final ServiceRequest serviceRequest1 = new ServiceRequest(
            null, true,
            "Software installation",
            "Customer requires installation of Microsoft Office.",
            LocalDateTime.now().plusDays(2),
            1L, null,
            "LOW",
            "Software Installation"
    );
    private final ChangeRequest changeRequest1 = new ChangeRequest(
            null, true,
            "Operating system upgrade",
            "Request to upgrade workstations to the latest supported operating system.",
            LocalDateTime.now().plusDays(5),
            1L, 1L,
            "MEDIUM",
            "Software Upgrade", "Windows 10"
    );

    @Test
    void shouldNotAssignUnavailableAgents() {
        when(agentService.getAllAvailableAgents())
                .thenReturn(List.of(agent1));

        assertThrows(UnavailableAgentException.class, ()->supportRequestService.addSupportRequest(testIncident2));

        verify(supportRequestRepository, never()).save(any());
    }

    @Test
    void shouldAssignSlaDeadline() {

        when(supportRequestRepository.save(any()))
                .thenReturn(testIncident3);
        when(supportRequestRepository.findAllOpenSupportRequests())
                .thenReturn(List.of(testIncident3, serviceRequest1, changeRequest1));
        when(agentService.getAllAvailableAgents())
                .thenReturn(List.of(agent2));
        when(slaRule.calculateDeadline("HIGH"))
                .thenReturn(LocalDateTime.now().plusHours(4));
        when(personalExtensionRule.hasThreeOpenRequests(any(), any(), any()))
                .thenReturn(false);

        assertEquals(LocalDateTime.now().plusHours(4).truncatedTo(ChronoUnit.SECONDS),
                supportRequestService.addSupportRequest(testIncident3).getSlaDeadline().truncatedTo(ChronoUnit.SECONDS));
        //Found the Chronounit seconds function in Stack overflow. Dates were not matching because of difference in milliseconds and no margin for datetime.
        verify(supportRequestRepository).save(any());
    }

    @Test
    void shouldNotAddIfCustomerHasThreeExistingOpen() {
        when(supportRequestRepository.findAllOpenSupportRequests())
                .thenReturn(List.of(testIncident1, serviceRequest1, changeRequest1));
        when(agentService.getAllAvailableAgents())
                .thenReturn(List.of(agent2));
        when(personalExtensionRule.hasThreeOpenRequests(any(), any(), any()))
                .thenReturn(true);

        assertThrows(CannotHaveMoreThanThreeRequestsException.class, () -> supportRequestService.addSupportRequest(testIncident2));

        verify(supportRequestRepository, never()).save(any());
    }

    @Test
    void shouldNotUpdateSupportRequestWhenClosed() {
        when(supportRequestRepository.findById(1L))
                .thenReturn(Optional.of(incident1));

        assertThrows(CannotAlterClosedRequestException.class, () -> supportRequestService.updateSupportRequest(testIncident2));

        verify(supportRequestRepository, never()).save(any());
    }

}