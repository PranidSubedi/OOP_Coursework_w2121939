package uk.ac.westminster.it_support_desk.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import uk.ac.westminster.it_support_desk.models.ChangeRequest;
import uk.ac.westminster.it_support_desk.models.Incident;
import uk.ac.westminster.it_support_desk.models.ServiceRequest;
import uk.ac.westminster.it_support_desk.models.SupportRequest;
import uk.ac.westminster.it_support_desk.services.SupportRequestService;

import java.util.List;

@RequestMapping("/requests")
@RestController
public class SupportRequestController {

    private final SupportRequestService supportRequestService;

    //Dependency Injection
    public SupportRequestController(SupportRequestService supportRequestService) {
        this.supportRequestService = supportRequestService;
    }

    @GetMapping
    public List<SupportRequest> getRequests() {
        return (supportRequestService.getAllRequests());
    }

    @GetMapping("/open")
    public List<SupportRequest> getOpenRequests() {
        return (supportRequestService.getAllOpenRequests());
    }

    @GetMapping("/{id}")
    public SupportRequest getRequestById(@PathVariable Long id) {
        return (supportRequestService.getRequestById(id));
    }

    @ResponseStatus (HttpStatus.CREATED)
    @PostMapping ("/incident")
    public SupportRequest addIncident (@RequestBody Incident request){
        return (supportRequestService.addSupportRequest(request));
    }

    @ResponseStatus (HttpStatus.CREATED)
    @PostMapping ("/service")
    public SupportRequest addServiceRequest (@RequestBody ServiceRequest request){
        return (supportRequestService.addSupportRequest(request));
    }

    @ResponseStatus (HttpStatus.CREATED)
    @PostMapping ("/change")
    public SupportRequest addChangeRequest (@RequestBody ChangeRequest request){
        return (supportRequestService.addSupportRequest(request));
    }

}
