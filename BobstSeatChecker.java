// Bobst Seat Checker Simulation in Java
// Rwan Zebib
// Beginner-friendly project

import java.util.Scanner;

public class BobstSeatChecker {

    // Total number of seats in the study area
    private static final int TOTAL_SEATS = 150;

    private static int takenSeats = 97;

    // List of valid NYU student IDs
    private static String[] validIDs = {"N1001", "N1002", "N1003", "N1004"};

    // Method to check if ID is valid
    public static boolean isValidID(String id) {
        for (String valid : validIDs) {
            if (valid.equals(id)) {
                return true;
            }
        }
        return false;
    }

    // Method to show seat status
    public static void showSeatStatus() {
        int availableSeats = TOTAL_SEATS - takenSeats;

        System.out.println("\n------ Bobst Seat Status ------");
        System.out.println("Total Seats: " + TOTAL_SEATS);
        System.out.println("Taken Seats: " + takenSeats);
        System.out.println("Available Seats: " + availableSeats);
        System.out.println("--------------------------------\n");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Bobst Seat Checker!");
        System.out.print("Please scan your NYU ID: ");
        String inputID = scanner.nextLine();

        if (isValidID(inputID)) {
            System.out.println("Access Granted ✔");
            showSeatStatus();
        } else {
            System.out.println("Access Denied ❌");
            System.out.println("Only NYU students can use this system.");
        }

        scanner.close();
    }
