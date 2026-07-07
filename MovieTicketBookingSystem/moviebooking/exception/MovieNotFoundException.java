package moviebooking.exception;

/**
 * Thrown when a requested movie ID does not exist in the system.
 */
public class MovieNotFoundException extends Exception {

    public MovieNotFoundException(String message) {
        super(message);
    }
}
