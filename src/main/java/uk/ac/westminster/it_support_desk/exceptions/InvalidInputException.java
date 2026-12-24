package uk.ac.westminster.it_support_desk.exceptions;

public class InvalidInputException extends RuntimeException{

    public InvalidInputException(){
        super ("Invalid input has been passed by the user");
    }
}
