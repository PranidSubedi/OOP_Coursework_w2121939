package uk.ac.westminster.it_support_desk.exceptions;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(Long id) {
        super("Customer of id " + id + " was not found");
    }
}
