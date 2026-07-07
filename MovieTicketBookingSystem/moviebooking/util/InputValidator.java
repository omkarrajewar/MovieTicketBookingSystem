package moviebooking.util;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Utility class providing reusable input validation and safe reading methods.
 * Centralizes validation logic so it is not duplicated across the application.
 */
public class InputValidator {

    /**
     * Safely reads an integer from the console.
     * Catches InputMismatchException so the application does not crash on bad input.
     */
    public static int readInt(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid whole number.");
            }
        }
    }

    /**
     * Safely reads a double (decimal) value from the console.
     */
    public static double readDouble(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid numeric value.");
            }
        }
    }

    /**
     * Reads a non-empty string from the console.
     */
    public static String readNonEmptyString(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be empty! Please try again.");
        }
    }

    /**
     * Validates that a mobile number contains exactly 10 digits.
     */
    public static String readMobileNumber(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String mobile = sc.nextLine().trim();
            if (mobile.matches("\\d{10}")) {
                return mobile;
            }
            System.out.println("Invalid mobile number! It must contain exactly 10 digits.");
        }
    }

    /**
     * Validates that a seat number lies within the valid range for a movie.
     */
    public static boolean isSeatNumberValid(int seatNumber, int totalSeats) {
        return seatNumber >= 1 && seatNumber <= totalSeats;
    }
}
