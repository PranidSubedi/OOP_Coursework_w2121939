package uk.ac.westminster.it_support_desk.controllers;

import org.springframework.web.bind.annotation.RestController;
import uk.ac.westminster.it_support_desk.services.SupportRequestService;

@RestController
public class SupportRequestController {

    private final SupportRequestService supportRequestService;

    //Dependency Injection
    public SupportRequestController(SupportRequestService supportRequestService){
        this.supportRequestService = supportRequestService;
    }


}
