package uk.ac.westminster.it_support_desk.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.service.annotation.GetExchange;
import uk.ac.westminster.it_support_desk.models.*;
import uk.ac.westminster.it_support_desk.services.SupportRequestService;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;


//Commit for this, you added two new exceptions and configured this controller.
@RequestMapping("/requests")
@RestController
public class SupportRequestController {

    private final SupportRequestService supportRequestService;

    //Dependency Injection
    public SupportRequestController(SupportRequestService supportRequestService) {
        this.supportRequestService = supportRequestService;
    }
    @Operation (summary = "Retrieve all support requests")
    @GetMapping
    public List<SupportRequest> getRequests() {
        return (supportRequestService.getAllRequests());
    }

    @Operation (summary = "Retrieve all open support requests")
    @GetMapping("/open")
    public List<SupportRequest> getOpenRequests() {
        return (supportRequestService.getAllOpenRequests());
    }

    @Operation (summary = "Retrieve support request using its ID")
    @GetMapping("/{id}")
    public SupportRequest getRequestById(@PathVariable Long id) {
        return (supportRequestService.getRequestById(id));
    }

    @Operation (summary = "Add an incident request")
    @ResponseStatus (HttpStatus.CREATED)
    @PostMapping ("/incident")
    public SupportRequest addIncident (@RequestBody Incident request){
        return (supportRequestService.addSupportRequest(request));
    }

    @Operation (summary = "Add a service request ")
    @ResponseStatus (HttpStatus.CREATED)
    @PostMapping ("/service")
    public SupportRequest addServiceRequest (@RequestBody ServiceRequest request){
        return (supportRequestService.addSupportRequest(request));
    }

    @Operation (summary = "Add a change request")
    @ResponseStatus (HttpStatus.CREATED)
    @PostMapping ("/change")
    public SupportRequest addChangeRequest (@RequestBody ChangeRequest request){
        return (supportRequestService.addSupportRequest(request));
    }

    @Operation (summary = "Delete request using its ID")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteRequest (@PathVariable Long id){
        supportRequestService.deleteSupportRequest(id);
    }

    @Operation (summary = "Search for requests using the title")
    @GetMapping ("/search")
    public List<SupportRequest> findByTitle (@RequestParam String title){
        return supportRequestService.findByTitle(title);
    }

    @Operation (summary = "Update an existing incident")
    @PutMapping ("/incident")
    public SupportRequest updateIncident (@RequestBody Incident request){
        return (supportRequestService.updateSupportRequest(request));
    }

    @Operation (summary = "Update an existing service request")
    @PutMapping ("/service")
    public SupportRequest updateServiceRequest (@RequestBody ServiceRequest request){
        return (supportRequestService.updateSupportRequest(request));
    }

    @Operation (summary = "Update an existing change request")
    @PutMapping ("/update")
    public SupportRequest updateChangeRequest (@RequestBody ChangeRequest request){
        return (supportRequestService.updateSupportRequest(request));
    }

    @Operation (summary = "Get all the noted associated with the request of any given id")
    @GetMapping("{id}/notes")
    public List<Note> getNotes (@PathVariable Long id){
        return supportRequestService.getNotesOfSpecificRequest(id);
    }


    @Operation (summary = "Get estimated Deadline for an Incident")
    @GetMapping("estimated/incident")
    public String getEstimateSLADeadlineForIncident (){
        return supportRequestService.getEstimateSlaDeadline(new Incident());
    }

    @Operation (summary = "Get estimated Deadline for a Service Request")
    @GetMapping("estimated/service")
    public String getEstimateSLADeadlineForServiceRequest (){
        return supportRequestService.getEstimateSlaDeadline(new ServiceRequest());
    }

    @Operation (summary = "Get estimated Deadline for an Change Request")
    @GetMapping("estimated/changeRequest")
    public String getEstimateSLADeadlineForChangeRequest (){
        return supportRequestService.getEstimateSlaDeadline(new ChangeRequest());
    }

    @GetMapping("/customer/{customerId}/can-make-request")
    @Operation(summary = "Check whether a customer can make another support request")
    public String canCustomerMakeAnotherRequest(
            @PathVariable Long customerId,
            @RequestParam Long supportRequestId) {

        return supportRequestService.canThisCustomerMakeARequestOfThisId(
                customerId, supportRequestId);
    }
}
