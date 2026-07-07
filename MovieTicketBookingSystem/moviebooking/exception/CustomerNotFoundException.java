package moviebooking.exception;

/**
 * Thrown when a requested customer ID does not exist in the system.
 */
public class CustomerNotFoundException extends Exception {

    public CustomerNotFoundException(String message) {
        super(message);
    }
}
