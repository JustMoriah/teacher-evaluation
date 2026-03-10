package edu.utvt.hr.evaluation.teacher.common;

public class NotFoundException extends RuntimeException {
    public NotFoundException() {
        super();
    }

    public NotFoundException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        String message = "No element found.";
        return super.getMessage() != null ? super.getMessage() : message;
    }
}
