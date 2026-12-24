package uk.ac.westminster.it_support_desk.exceptions;

public class InvalidInputException extends RuntimeException{

    public InvalidInputException(){
        super("Invalid input: one or more supplied values are missing, invalid, or outside the permitted range.");
    }
}
