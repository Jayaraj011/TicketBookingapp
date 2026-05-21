import java.util.ArrayList;
import java.util.Scanner;

// Ticket Class
class Ticket {
    int ticketId;
    String passengerName;
    String source;
    String destination;

    // Constructor
    Ticket(int ticketId, String passengerName, String source, String destination) {
        this.ticketId = ticketId;
        this.passengerName = passengerName;
        this.source = source;
        this.destination = destination;
    }

    // Display Ticket Details
    void displayTicket() {
        System.out.println("\n----- Ticket Details -----");
        System.out.println("Ticket ID      : " + ticketId);
        System.out.println("Passenger Name : " + passengerName);
        System.out.println("From           : " + source);
        System.out.println("To             : " + destination);
        System.out.println("----------------------------");
    }
}

// Main Class
public class TicketBookingApp {

    static ArrayList<Ticket> ticketList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int ticketCounter = 1001;

    // Book Ticket
    public static void bookTicket() {

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Source: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();

        // Validation
        if (name.isEmpty() || source.isEmpty() || destination.isEmpty()) {
            System.out.println("Fields cannot be empty!");
            return;
        }

        Ticket ticket = new Ticket(ticketCounter++, name, source, destination);

        ticketList.add(ticket);

        System.out.println("Ticket Booked Successfully!");
        ticket.displayTicket();
    }

    // View Tickets
    public static void viewTickets() {

        if (ticketList.isEmpty()) {
            System.out.println("No Tickets Booked.");
            return;
        }

        System.out.println("\n===== Booked Tickets =====");

        for (Ticket ticket : ticketList) {
            ticket.displayTicket();
        }
    }

    // Cancel Ticket
    public static void cancelTicket() {

        System.out.print("Enter Ticket ID to Cancel: ");
        int id = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Ticket ticket : ticketList) {

            if (ticket.ticketId == id) {
                ticketList.remove(ticket);
                System.out.println("Ticket Cancelled Successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Ticket Not Found!");
        }
    }

    // Main Method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n====== Ticket Booking System ======");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Tickets");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");

            System.out.print("Enter Your Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    bookTicket();
                    break;

                case 2:
                    viewTickets();
                    break;

                case 3:
                    cancelTicket();
                    break;

                case 4:
                    System.out.println("Thank You for Using Ticket Booking System!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}