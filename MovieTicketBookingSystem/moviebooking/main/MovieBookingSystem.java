package moviebooking.main;

import moviebooking.exception.CustomerNotFoundException;
import moviebooking.exception.InvalidChoiceException;
import moviebooking.exception.MovieNotFoundException;
import moviebooking.exception.SeatAlreadyBookedException;
import moviebooking.model.Booking;
import moviebooking.model.Customer;
import moviebooking.model.Movie;
import moviebooking.service.BookingService;
import moviebooking.service.CustomerService;
import moviebooking.service.MovieService;
import moviebooking.util.InputValidator;

import java.util.List;
import java.util.Scanner;

/**
 * Entry point of the Movie Ticket Booking System.
 * Displays a menu-driven console interface and delegates all business
 * logic to the respective service classes.
 */
public class MovieBookingSystem {

    private static final Scanner sc = new Scanner(System.in);
    private static final MovieService movieService = new MovieService();
    private static final CustomerService customerService = new CustomerService();
    private static final BookingService bookingService = new BookingService();

    public static void main(String[] args) {
        System.out.println("===== Welcome to Movie Ticket Booking System =====");

        boolean running = true;
        while (running) {
            try {
                printMenu();
                int choice = InputValidator.readInt(sc, "Enter Choice: ");

                switch (choice) {
                    case 1:
                        addMovie();
                        break;
                    case 2:
                        viewAllMovies();
                        break;
                    case 3:
                        searchMovieById();
                        break;
                    case 4:
                        registerCustomer();
                        break;
                    case 5:
                        viewCustomers();
                        break;
                    case 6:
                        bookTicket();
                        break;
                    case 7:
                        cancelBooking();
                        break;
                    case 8:
                        viewAllBookings();
                        break;
                    case 9:
                        checkSeatAvailability();
                        break;
                    case 10:
                        running = false;
                        System.out.println("Thank you for using Movie Ticket Booking System. Goodbye!");
                        break;
                    default:
                        throw new InvalidChoiceException("Invalid choice! Please select a number between 1 and 10.");
                }
            } catch (InvalidChoiceException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                // Safety net so the application never crashes unexpectedly
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }

        sc.close();
    }

    /**
     * Prints the main menu.
     */
    private static void printMenu() {
        System.out.println("\n===== Movie Ticket Booking System =====");
        System.out.println("1. Add Movie");
        System.out.println("2. View All Movies");
        System.out.println("3. Search Movie by ID");
        System.out.println("4. Register Customer");
        System.out.println("5. View Customers");
        System.out.println("6. Book Ticket");
        System.out.println("7. Cancel Booking");
        System.out.println("8. View All Bookings");
        System.out.println("9. Check Seat Availability");
        System.out.println("10. Exit");
    }

    // ---------------------------------------------------------------
    // Movie related menu operations
    // ---------------------------------------------------------------

    private static void addMovie() {
        System.out.println("\n--- Add New Movie ---");
        int movieId = InputValidator.readInt(sc, "Enter Movie ID: ");

        if (movieService.isMovieIdExists(movieId)) {
            System.out.println("Error: A movie with ID " + movieId + " already exists!");
            return;
        }

        String name = InputValidator.readNonEmptyString(sc, "Enter Movie Name: ");
        String genre = InputValidator.readNonEmptyString(sc, "Enter Genre: ");
        int duration = InputValidator.readInt(sc, "Enter Duration (minutes): ");
        String language = InputValidator.readNonEmptyString(sc, "Enter Language: ");
        double ticketPrice = InputValidator.readDouble(sc, "Enter Ticket Price: ");
        int totalSeats = InputValidator.readInt(sc, "Enter Total Seats: ");

        if (totalSeats <= 0 || duration <= 0 || ticketPrice < 0) {
            System.out.println("Error: Duration, ticket price and total seats must be positive values!");
            return;
        }

        Movie movie = new Movie(movieId, name, genre, duration, language, ticketPrice, totalSeats);
        boolean added = movieService.addMovie(movie);

        if (added) {
            System.out.println("Movie added successfully!");
        } else {
            System.out.println("Error: Could not add movie. Movie ID already exists!");
        }
    }

    private static void viewAllMovies() {
        System.out.println("\n--- All Movies ---");
        if (!movieService.hasMovies()) {
            System.out.println("No movies available in the system.");
            return;
        }

        List<Movie> movies = movieService.getAllMovies();
        for (Movie movie : movies) {
            System.out.println(movie);
            System.out.println("--------------------------------------------");
        }
    }

    private static void searchMovieById() {
        System.out.println("\n--- Search Movie ---");
        int movieId = InputValidator.readInt(sc, "Enter Movie ID to search: ");
        try {
            Movie movie = movieService.searchMovieById(movieId);
            System.out.println(movie);
        } catch (MovieNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------------------------------------------------------------
    // Customer related menu operations
    // ---------------------------------------------------------------

    private static void registerCustomer() {
        System.out.println("\n--- Register Customer ---");
        int customerId = InputValidator.readInt(sc, "Enter Customer ID: ");

        if (customerService.isCustomerIdExists(customerId)) {
            System.out.println("Error: A customer with ID " + customerId + " already exists!");
            return;
        }

        String name = InputValidator.readNonEmptyString(sc, "Enter Customer Name: ");
        String mobile = InputValidator.readMobileNumber(sc, "Enter Mobile Number (10 digits): ");

        Customer customer = new Customer(customerId, name, mobile);
        boolean registered = customerService.registerCustomer(customer);

        if (registered) {
            System.out.println("Customer registered successfully!");
        } else {
            System.out.println("Error: Could not register customer. Customer ID already exists!");
        }
    }

    private static void viewCustomers() {
        System.out.println("\n--- All Customers ---");
        if (!customerService.hasCustomers()) {
            System.out.println("No customers registered yet.");
            return;
        }

        for (Customer customer : customerService.getAllCustomers()) {
            System.out.println(customer);
            System.out.println("--------------------------------------------");
        }
    }

    // ---------------------------------------------------------------
    // Booking related menu operations
    // ---------------------------------------------------------------

    private static void bookTicket() {
        System.out.println("\n--- Book Ticket ---");
        try {
            if (!movieService.hasMovies()) {
                System.out.println("No movies available to book. Please add a movie first.");
                return;
            }
            if (!customerService.hasCustomers()) {
                System.out.println("No customers registered. Please register a customer first.");
                return;
            }

            int movieId = InputValidator.readInt(sc, "Enter Movie ID: ");
            Movie movie = movieService.searchMovieById(movieId);

            if (movie.getAvailableSeats() <= 0) {
                System.out.println("Sorry, no seats are available for this movie!");
                return;
            }

            int customerId = InputValidator.readInt(sc, "Enter Customer ID: ");
            Customer customer = customerService.getCustomerById(customerId);

            int seatNumber = InputValidator.readInt(sc, "Enter Seat Number (1 to " + movie.getTotalSeats() + "): ");

            if (!InputValidator.isSeatNumberValid(seatNumber, movie.getTotalSeats())) {
                System.out.println("Error: Seat number must be between 1 and " + movie.getTotalSeats() + "!");
                return;
            }

            Booking booking = bookingService.bookTicket(customer, movie, seatNumber);

            System.out.println("\nBooking Confirmed!");
            System.out.println(booking);
            System.out.println("Total Ticket Amount: Rs. " + booking.getTotalAmount());
            System.out.println("Remaining Available Seats for " + movie.getMovieName() + ": " + movie.getAvailableSeats());

        } catch (MovieNotFoundException | CustomerNotFoundException | SeatAlreadyBookedException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void cancelBooking() {
        System.out.println("\n--- Cancel Booking ---");
        if (!bookingService.hasBookings()) {
            System.out.println("No bookings exist to cancel.");
            return;
        }

        int bookingId = InputValidator.readInt(sc, "Enter Booking ID to cancel: ");
        Booking cancelled = bookingService.cancelBooking(bookingId);

        if (cancelled == null) {
            System.out.println("Error: Booking with ID " + bookingId + " does not exist!");
        } else {
            System.out.println("Booking cancelled successfully!");
            System.out.println("Seat " + cancelled.getSeatNumber() + " for movie '" +
                    cancelled.getMovie().getMovieName() + "' is now available.");
            System.out.println("Available Seats now: " + cancelled.getMovie().getAvailableSeats());
        }
    }

    private static void viewAllBookings() {
        System.out.println("\n--- All Bookings ---");
        if (!bookingService.hasBookings()) {
            System.out.println("No bookings have been made yet.");
            return;
        }

        for (Booking booking : bookingService.getAllBookings()) {
            System.out.println(booking);
        }
    }

    private static void checkSeatAvailability() {
        System.out.println("\n--- Check Seat Availability ---");
        try {
            int movieId = InputValidator.readInt(sc, "Enter Movie ID: ");
            Movie movie = movieService.searchMovieById(movieId);

            List<Integer> bookedSeats = bookingService.getBookedSeatNumbers(movie);
            List<Integer> availableSeats = bookingService.getAvailableSeatNumbers(movie);

            System.out.println("Movie: " + movie.getMovieName());
            System.out.println("Total Seats     : " + movie.getTotalSeats());
            System.out.println("Booked Seats    : " + (bookedSeats.isEmpty() ? "None" : bookedSeats));
            System.out.println("Available Seats : " + (availableSeats.isEmpty() ? "None" : availableSeats));
            System.out.println("Available Seat Count: " + movie.getAvailableSeats());

        } catch (MovieNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
