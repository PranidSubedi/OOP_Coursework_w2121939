package uk.ac.westminster.it_support_desk.repositories;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.it_support_desk.models.Customer;

import java.util.*;

@Repository
public class InMemoryCustomerRepository implements CustomerRepository{

    private final Map<Long, Customer> customerStore = new HashMap<>();
    private long nextId = 1L;

    public InMemoryCustomerRepository() {
        save(new Customer("john.smith@email.com", "John Smith", null));
        save(new Customer("sarah.jones@email.com", "Sarah Jones", null));
        save(new Customer("david.brown@email.com", "David Brown", null));
        save(new Customer("emma.wilson@email.com", "Emma Wilson", null));
        save(new Customer("oliver.taylor@email.com", "Oliver Taylor", null));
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
