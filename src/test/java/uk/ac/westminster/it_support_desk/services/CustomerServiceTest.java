package uk.ac.westminster.it_support_desk.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.it_support_desk.exceptions.CustomerNotFoundException;
import uk.ac.westminster.it_support_desk.exceptions.InvalidInputException;
import uk.ac.westminster.it_support_desk.models.Customer;
import uk.ac.westminster.it_support_desk.repositories.CustomerRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    /*
    public InMemoryCustomerRepository() {
        save(new Customer("john.smith@email.com", "John Smith", null));
        save(new Customer("sarah.jones@email.com", "Sarah Jones", null));
        save(new Customer("david.brown@email.com", "David Brown", null));
        save(new Customer("emma.wilson@email.com", "Emma Wilson", null));
        save(new Customer("oliver.taylor@email.com", "Oliver Taylor", null));
    }
     */

    @Test
    void shouldThrowCustomerNotFound(){
        when(customerRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(CustomerNotFoundException.class, ()->customerService.getCustomerById(99L));
        verify(customerRepository).findById(any());
    }

    @Test
    void shouldReturnCustomerWhenFound(){
        Customer testCustomer = new Customer("john.smith@email.com", "John Smith", 1L);
        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(testCustomer));

        assertEquals(testCustomer, customerService.getCustomerById(1L));
        verify(customerRepository).findById(any());
    }

    @Test
    void shouldRejectNullCustomerWhenAdding(){
        Customer testCustomer = new Customer();
        assertThrows(InvalidInputException.class, ()->customerService.addCustomer(testCustomer));
        verify(customerRepository,never()).save(any());
    }


}