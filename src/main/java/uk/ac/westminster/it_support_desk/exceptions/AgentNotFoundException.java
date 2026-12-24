package uk.ac.westminster.it_support_desk.exceptions;

public class AgentNotFoundException extends RuntimeException {

    public AgentNotFoundException(Long id) {
        super("Agent of ID " + id + " was not found");
    }
}
