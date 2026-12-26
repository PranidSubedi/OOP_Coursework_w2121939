package uk.ac.westminster.it_support_desk.controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import uk.ac.westminster.it_support_desk.models.Customer;
import uk.ac.westminster.it_support_desk.services.CustomerService;

import java.util.List;

@RequestMapping("/customers")
@RestController
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController (CustomerService customerService){
        this.customerService = customerService;
    }

    @Operation(summary = "Retrieve all customers")
    @GetMapping
    public List<Customer> getCustomers() {
        return customerService.getAllCustomers();
    }

    @Operation (summary = "Retrieve customer using their ID")
    @GetMapping ("/{id}")
    public Customer getCustomerById (@PathVariable Long id){
        return customerService.getCustomerById(id);
    }

    @Operation (summary = "Add a customer")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Customer addCustomer (@RequestBody Customer customer){
        return customerService.addCustomer(customer);
    }

    @Operation (summary = "Delete a customer using their ID")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteCustomer (@PathVariable Long id){
        customerService.deleteCustomer(id);
    }

    @Operation (summary = "Search for customers using their name")
    @GetMapping("/search")
    public List<Customer> findByName (@RequestParam String name){
        return customerService.findByName(name);
    }

    @Operation (summary = "Update an existing customer")
    @PutMapping ("/change")
    public Customer updateCustomer (@RequestBody Customer customer){
        return customerService.updateCustomer(customer);
    }


}
