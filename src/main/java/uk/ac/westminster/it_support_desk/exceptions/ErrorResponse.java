package uk.ac.westminster.it_support_desk.exceptions;

import java.time.LocalDateTime;

public class ErrorResponse { //Standardizing body of each error response
    private String message;
    private int status;
    private LocalDateTime time;

    public ErrorResponse (String message, int status){
        this.message = message;
        this.status = status;
        this.time = LocalDateTime.now();
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }

    public LocalDateTime getTime() {
        return time;
    }

}
