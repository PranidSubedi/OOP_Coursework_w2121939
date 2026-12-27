package uk.ac.westminster.it_support_desk.exceptions;

public class CannotHaveMoreThanThreeRequestsException extends RuntimeException{

    public CannotHaveMoreThanThreeRequestsException(Long id){
        super ("A customer cannot have 3 open requests. Customer of ID " + id + " already has 3 open requests.");
    }
}
