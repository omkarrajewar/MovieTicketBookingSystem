package moviebooking.model;

import java.time.LocalDate;

/**
 * Represents a Booking entity.
 * Demonstrates Composition - a Booking is composed of a Customer object and a Movie object.
 */
public class Booking {

    private int bookingId;
    private Customer customer;
    private Movie movie;
    private int seatNumber;
    private LocalDate bookingDate;
    private double totalAmount;

    public Booking(int bookingId, Customer customer, Movie movie, int seatNumber,
                    LocalDate bookingDate, double totalAmount) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.movie = movie;
        this.seatNumber = seatNumber;
        this.bookingDate = bookingDate;
        this.totalAmount = totalAmount;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "--------------------------------------------" +
                "\nBooking ID     : " + bookingId +
                "\nCustomer Name  : " + customer.getCustomerName() +
                "\nCustomer Mobile: " + customer.getMobileNumber() +
                "\nMovie Name     : " + movie.getMovieName() +
                "\nSeat Number    : " + seatNumber +
                "\nBooking Date   : " + bookingDate +
                "\nTotal Amount   : Rs. " + totalAmount +
                "\n--------------------------------------------";
    }
}
