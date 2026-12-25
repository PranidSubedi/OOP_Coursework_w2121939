package uk.ac.westminster.it_support_desk.exceptions;

public class UnavailableAgentException extends RuntimeException {
    public UnavailableAgentException(Long id) {
        super("Agent of ID " + id + " is unavailable");
    }
}
