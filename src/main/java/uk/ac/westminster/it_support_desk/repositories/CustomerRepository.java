package uk.ac.westminster.it_support_desk.repositories;

import uk.ac.westminster.it_support_desk.models.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository {
    List<Customer> findAllCustomers();
    Optional<Customer> findCustomerById(Long id);
    Customer saveCustomer (Customer customer);
    void deleteCustomer(Long id);
}
