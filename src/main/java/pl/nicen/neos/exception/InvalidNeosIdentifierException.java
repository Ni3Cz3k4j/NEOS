package pl.nicen.neos.exception;

public class InvalidNeosIdentifierException extends RuntimeException {
    public InvalidNeosIdentifierException(String message) {
        super(message);
    }

    public InvalidNeosIdentifierException(String message, Throwable cause) {
        super(message, cause);
    }
}