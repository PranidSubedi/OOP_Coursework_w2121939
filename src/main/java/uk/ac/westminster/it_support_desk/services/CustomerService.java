package uk.ac.westminster.it_support_desk.services;

import org.springframework.stereotype.Service;
import uk.ac.westminster.it_support_desk.exceptions.CustomerNotFoundException;
import uk.ac.westminster.it_support_desk.exceptions.InvalidInputException;
import uk.ac.westminster.it_support_desk.models.Customer;
import uk.ac.westminster.it_support_desk.repositories.CustomerRepository;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id) {
        if (id != null && id > 0) {
            return customerRepository.findById(id)
                    .orElseThrow(() -> (new CustomerNotFoundException(id)));
        } else {
            throw new InvalidInputException();
        }
    }

    public Customer addCustomer(Customer customer) {
        if (customer == null ||
                customer.getCustomerName() == null ||
                customer.getCustomerName().isBlank() ||
                customer.getCustomerEmail() == null ||
                customer.getCustomerEmail().isBlank() ||
                (customer.getCustomerId() != null &&
                        customer.getCustomerId() <= 0)) {
            throw new InvalidInputException();
        }

        return customerRepository.save(customer);
    }

    public void deleteCustomer(Long id) {
        if (id != null && id > 0) {
            getCustomerById(id);
            customerRepository.delete(id);
        } else {
            throw new InvalidInputException();
        }
    }

    public List<Customer> findByName(String name) {
        return (getAllCustomers().stream()
                .filter((customer) -> (customer.getCustomerName().contains(name)))
                .toList());
    }

    public Customer updateCustomer (Customer customer){
        if (customer == null || customer.getCustomerId() == null){
            throw new InvalidInputException();
        }
        getCustomerById(customer.getCustomerId());
        return addCustomer(customer);
    }
}
