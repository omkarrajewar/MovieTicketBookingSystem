package moviebooking.service;

import moviebooking.exception.SeatAlreadyBookedException;
import moviebooking.model.Booking;
import moviebooking.model.Customer;
import moviebooking.model.Movie;
import moviebooking.model.Seat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Handles all business logic related to ticket bookings.
 * Maintains seat maps per movie and tracks booking records.
 */
public class BookingService {

    private Map<Integer, Booking> bookings;          // bookingId -> Booking
    private Set<String> bookedSeats;                  // key format: "movieId-seatNumber"
    private Map<Integer, List<Seat>> seatsByMovie;     // movieId -> list of Seat objects
    private int bookingIdCounter;

    public BookingService() {
        this.bookings = new HashMap<>();
        this.bookedSeats = new HashSet<>();
        this.seatsByMovie = new HashMap<>();
        this.bookingIdCounter = 1001; // Starting booking ID
    }

    /**
     * Builds a unique key to track a seat for a specific movie.
     */
    private String buildSeatKey(int movieId, int seatNumber) {
        return movieId + "-" + seatNumber;
    }

    /**
     * Lazily initializes the seat list for a movie the first time it is needed.
     */
    private List<Seat> getOrCreateSeatList(Movie movie) {
        return seatsByMovie.computeIfAbsent(movie.getMovieId(), id -> {
            List<Seat> seats = new ArrayList<>();
            for (int i = 1; i <= movie.getTotalSeats(); i++) {
                seats.add(new Seat(i));
            }
            return seats;
        });
    }

    /**
     * Books a ticket for the given customer and movie at the specified seat number.
     * Reduces available seats and generates a booking ID automatically.
     *
     * @throws SeatAlreadyBookedException if the requested seat is already booked.
     */
    public Booking bookTicket(Customer customer, Movie movie, int seatNumber)
            throws SeatAlreadyBookedException {

        String seatKey = buildSeatKey(movie.getMovieId(), seatNumber);

        if (bookedSeats.contains(seatKey)) {
            throw new SeatAlreadyBookedException(
                    "Seat " + seatNumber + " is already booked for movie: " + movie.getMovieName());
        }

        List<Seat> seatList = getOrCreateSeatList(movie);
        Seat seat = seatList.get(seatNumber - 1);
        seat.setBooked(true);
        bookedSeats.add(seatKey);

        movie.bookSeat(); // reduce available seat count

        int bookingId = bookingIdCounter++;
        double totalAmount = movie.getTicketPrice();

        Booking booking = new Booking(bookingId, customer, movie, seatNumber,
                LocalDate.now(), totalAmount);
        bookings.put(bookingId, booking);

        return booking;
    }

    /**
     * Cancels an existing booking, frees the seat, and increases available seats.
     *
     * @return the cancelled Booking object, or null if the booking ID does not exist.
     */
    public Booking cancelBooking(int bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            return null;
        }

        Movie movie = booking.getMovie();
        int seatNumber = booking.getSeatNumber();
        String seatKey = buildSeatKey(movie.getMovieId(), seatNumber);

        bookedSeats.remove(seatKey);
        List<Seat> seatList = seatsByMovie.get(movie.getMovieId());
        if (seatList != null) {
            seatList.get(seatNumber - 1).setBooked(false);
        }

        movie.releaseSeat(); // increase available seat count
        bookings.remove(bookingId);

        return booking;
    }

    /**
     * Checks if a specific seat is already booked for a given movie.
     */
    public boolean isSeatBooked(int movieId, int seatNumber) {
        return bookedSeats.contains(buildSeatKey(movieId, seatNumber));
    }

    /**
     * Returns a list of booked seat numbers for a given movie.
     */
    public List<Integer> getBookedSeatNumbers(Movie movie) {
        List<Integer> booked = new ArrayList<>();
        List<Seat> seatList = getOrCreateSeatList(movie);
        for (Seat seat : seatList) {
            if (seat.isBooked()) {
                booked.add(seat.getSeatNumber());
            }
        }
        return booked;
    }

    /**
     * Returns a list of available seat numbers for a given movie.
     */
    public List<Integer> getAvailableSeatNumbers(Movie movie) {
        List<Integer> available = new ArrayList<>();
        List<Seat> seatList = getOrCreateSeatList(movie);
        for (Seat seat : seatList) {
            if (!seat.isBooked()) {
                available.add(seat.getSeatNumber());
            }
        }
        return available;
    }

    /**
     * Returns all bookings currently stored in the system.
     */
    public Collection<Booking> getAllBookings() {
        return bookings.values();
    }

    /**
     * Returns true if a booking with the given ID exists.
     */
    public boolean bookingExists(int bookingId) {
        return bookings.containsKey(bookingId);
    }

    /**
     * Returns true if there is at least one booking in the system.
     */
    public boolean hasBookings() {
        return !bookings.isEmpty();
    }
}
