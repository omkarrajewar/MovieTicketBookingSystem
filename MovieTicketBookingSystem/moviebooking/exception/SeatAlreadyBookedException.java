package moviebooking.exception;

/**
 * Thrown when an attempt is made to book a seat that is already booked.
 */
public class SeatAlreadyBookedException extends Exception {

    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}
