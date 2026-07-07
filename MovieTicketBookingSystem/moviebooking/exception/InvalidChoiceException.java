package moviebooking.exception;

/**
 * Thrown when the user selects an invalid menu option.
 */
public class InvalidChoiceException extends Exception {

    public InvalidChoiceException(String message) {
        super(message);
    }
}
