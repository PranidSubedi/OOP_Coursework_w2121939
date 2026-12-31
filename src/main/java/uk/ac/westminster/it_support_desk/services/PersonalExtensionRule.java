package uk.ac.westminster.it_support_desk.services;

import org.springframework.stereotype.Component;
import uk.ac.westminster.it_support_desk.models.SupportRequest;

import java.util.List;

@Component
public class PersonalExtensionRule {

    public boolean hasThreeOpenRequests(List<SupportRequest> listOfOpenRequests,
                                        Long customerIdOfRequest, Long supportRequestIdOfRequest) {
        List<SupportRequest> listOfOpenRequestsOfThisCustomer =
                listOfOpenRequests.stream()
                        .filter(request ->
                                request.getCustomerID().equals(customerIdOfRequest))
                        .filter(request ->
                                !request.getSupportRequestId().equals(supportRequestIdOfRequest)) // If the request id is same as one of the open requests,
                                                                                    // it is being updated and doesn't breach this rule
                        .toList();
        if (listOfOpenRequestsOfThisCustomer.size() >= 3) {
            return true;
        } else {
            return false;
        }

    }
}
