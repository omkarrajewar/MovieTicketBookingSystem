# Movie Ticket Booking System

A Core Java, console-based Movie Ticket Booking System built using pure Object-Oriented
Programming principles and the Java Collections Framework. No external libraries, frameworks,
or databases are used — all data is stored in memory for the duration of the program.

## Package Structure

```
moviebooking/
│
├── model/
│   ├── Movie.java
│   ├── Customer.java
│   ├── Booking.java
│   └── Seat.java
│
├── service/
│   ├── MovieService.java
│   ├── CustomerService.java
│   └── BookingService.java
│
├── exception/
│   ├── MovieNotFoundException.java
│   ├── SeatAlreadyBookedException.java
│   ├── CustomerNotFoundException.java
│   └── InvalidChoiceException.java
│
├── util/
│   └── InputValidator.java
│
└── main/
    └── MovieBookingSystem.java
```

## Features

1. Add Movie
2. View All Movies
3. Search Movie by ID
4. Register Customer
5. View Customers
6. Book Ticket
7. Cancel Booking
8. View All Bookings
9. Check Seat Availability
10. Exit

## Key Design Points

- **Collections used:** `ArrayList<Movie>`, `HashMap<Integer, Customer>`,
  `HashMap<Integer, Booking>`, `HashSet<String>` (booked seat keys), and
  `PriorityQueue<Movie>` (optional price-sorted view).
- **Composition:** `Booking` is composed of a `Customer` object and a `Movie` object.
- **Encapsulation:** All model fields are private with public getters/setters.
- **Custom Exceptions:** `MovieNotFoundException`, `CustomerNotFoundException`,
  `SeatAlreadyBookedException`, `InvalidChoiceException` — all handled gracefully so the
  application never crashes.
- **Validation:** Unique movie/customer IDs, seat number range checks, safe numeric input
  parsing (guards against `InputMismatchException` / `NumberFormatException`).
- **Auto-generated Booking IDs:** Start at `1001` and increment automatically.

## How to Compile and Run

### Using the command line (from the project root folder, the one containing `moviebooking/`):

```bash
# Compile
javac -d out moviebooking/model/*.java moviebooking/exception/*.java moviebooking/util/*.java moviebooking/service/*.java moviebooking/main/*.java

# Run
java -cp out moviebooking.main.MovieBookingSystem
```

### Using an IDE (IntelliJ IDEA / Eclipse / VS Code / NetBeans)

1. Open/Import the project folder as a Java project.
2. Ensure the `moviebooking` folder is marked as the source root.
3. Run `moviebooking.main.MovieBookingSystem` (the class containing `public static void main`).

No additional setup, dependencies, or configuration is required — this project uses only
the standard Java SE library.
