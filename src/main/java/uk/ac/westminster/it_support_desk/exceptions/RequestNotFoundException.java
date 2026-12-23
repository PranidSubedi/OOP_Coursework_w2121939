package uk.ac.westminster.it_support_desk.exceptions;

public class RequestNotFoundException extends RuntimeException {

    public RequestNotFoundException(Long id){
        super ("A Request of id " + id + " was not found");
    }
}
