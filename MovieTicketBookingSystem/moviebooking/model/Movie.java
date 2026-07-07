package moviebooking.model;

/**
 * Represents a Movie entity in the Movie Ticket Booking System.
 * Encapsulates all details related to a movie including seat availability.
 */
public class Movie implements Comparable<Movie> {

    private int movieId;
    private String movieName;
    private String genre;
    private int duration; // duration in minutes
    private String language;
    private double ticketPrice;
    private int totalSeats;
    private int availableSeats;

    public Movie(int movieId, String movieName, String genre, int duration,
                 String language, double ticketPrice, int totalSeats) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.genre = genre;
        this.duration = duration;
        this.language = language;
        this.ticketPrice = ticketPrice;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats; // Initially all seats are available
    }

    // ----- Getters and Setters (Encapsulation) -----

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    /**
     * Reduces available seats by one when a ticket is booked.
     */
    public void bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
        }
    }

    /**
     * Increases available seats by one when a booking is cancelled.
     */
    public void releaseSeat() {
        if (availableSeats < totalSeats) {
            availableSeats++;
        }
    }

    /**
     * Used by PriorityQueue to sort movies by ticket price (ascending).
     */
    @Override
    public int compareTo(Movie other) {
        return Double.compare(this.ticketPrice, other.ticketPrice);
    }

    @Override
    public String toString() {
        return "Movie ID       : " + movieId +
                "\nMovie Name     : " + movieName +
                "\nGenre          : " + genre +
                "\nDuration       : " + duration + " mins" +
                "\nLanguage       : " + language +
                "\nTicket Price   : Rs. " + ticketPrice +
                "\nTotal Seats    : " + totalSeats +
                "\nAvailable Seats: " + availableSeats;
    }
}
