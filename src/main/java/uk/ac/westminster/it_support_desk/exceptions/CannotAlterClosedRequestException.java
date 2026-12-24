package uk.ac.westminster.it_support_desk.exceptions;

public class CannotAlterClosedRequestException extends RuntimeException{
    public CannotAlterClosedRequestException() {
        super("Business Rule: Closed Request cannot be changed or reassigned");
    }
}
