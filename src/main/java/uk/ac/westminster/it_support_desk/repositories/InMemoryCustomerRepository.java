package uk.ac.westminster.it_support_desk.repositories;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.it_support_desk.models.Customer;

import java.util.*;

@Repository
public class InMemoryCustomerRepository implements CustomerRepository{

    private final Map<Long, Customer> customerStore = new HashMap<>();
    private long nextId = 1L;

    public  InMemoryCustomerRepository(){

    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(customerStore.values());
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return Optional.ofNullable(customerStore.get(id));
    }

    @Override
    public Customer save(Customer customer) {
        if (customer.getCustomerId() == null) {
            customer.setCustomerId(nextId);
            nextId++;
        }
        customerStore.put(customer.getCustomerId(), customer);
        return customer;
    }

    @Override
    public void delete(Long id) {
        customerStore.remove(id);
    }
}
