package souradippatra.SpringBoot_BookStore_GraphQL.exception;

/**
 * Simple custom exception used when a requested resource cannot be found.
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException() { super(); }
    public ResourceNotFoundException(String message) { super(message); }
    public ResourceNotFoundException(String message, Throwable cause) { super(message, cause); }
    public ResourceNotFoundException(Throwable cause) { super(cause); }
}
