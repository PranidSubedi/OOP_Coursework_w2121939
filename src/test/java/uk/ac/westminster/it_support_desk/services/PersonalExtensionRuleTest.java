
package uk.ac.westminster.it_support_desk.services;

import org.junit.jupiter.api.Test;

import uk.ac.westminster.it_support_desk.models.Incident;
import uk.ac.westminster.it_support_desk.models.SupportRequest;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PersonalExtensionRuleTest {

    private final PersonalExtensionRule personalExtensionRule =
            new PersonalExtensionRule();

    @Test
    void shouldReturnTrueWhenCustomerHasThreeOpenRequests() {

        SupportRequest request1 = new Incident(
                1L, true, "Issue 1", "Description 1",
                null, 1L, 1L, "HIGH",
                "Computer", 2, "High");

        SupportRequest request2 = new Incident(
                2L, true, "Issue 2", "Description 2",
                null, 1L, 1L, "MEDIUM",
                "Network", 3, "Medium");

        SupportRequest request3 = new Incident(
                3L, true, "Issue 3", "Description 3",
                null, 1L, 1L, "LOW",
                "Printer", 1, "Low");

        List<SupportRequest> requests =
                List.of(request1, request2, request3);

        assertEquals(true, personalExtensionRule.hasThreeOpenRequests(
                requests, 1L, null) );
    }

    @Test
    void shouldReturnFalseWhenCustomerHasOnlyTwoOpenRequests() {

        SupportRequest request1 = new Incident(
                1L, true, "Issue 1", "Description 1",
                null, 1L, 1L, "HIGH",
                "Computer", 2, "High");

        SupportRequest request2 = new Incident(
                2L, true, "Issue 2", "Description 2",
                null, 1L, 1L, "MEDIUM",
                "Network", 3, "Medium");

        List<SupportRequest> requests =
                List.of(request1, request2);

        assertEquals(false, personalExtensionRule.hasThreeOpenRequests(
                requests, 1L, null) );
    }
}
