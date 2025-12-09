// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class FlightReservationApp {
    public static void main(String[] args) {
        FlightService service = new FlightService();
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        System.out.println("Welcome to the Flight Reservation System!");

        while (true) {
            System.out.println("\nOptions:\n1. Search Flights\n2. Book Flight\n3. View My Reservations\n4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter destination: ");
                    String dest = scanner.nextLine();
                    System.out.print("Enter date (yyyy-MM-dd HH:mm): ");
                    String dateInput = scanner.nextLine();
                    LocalDateTime date = LocalDateTime.parse(dateInput, formatter);
                    List<Flight> foundFlights = service.searchFlights(dest, date);
                    if (foundFlights.isEmpty()) {
                        System.out.println("No flights found for the given destination and date.");
                    } else {
                        foundFlights.forEach(System.out::println);
                    }
                    break;
                case 2:
                    System.out.print("Enter your name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter flight number: ");
                    String flightNumber = scanner.nextLine();
                    System.out.print("Number of seats to book: ");
                    int seats = scanner.nextInt();
                    Flight flightToBook = service.searchFlights("", LocalDateTime.now()).stream()
                            .filter(f -> f.getFlightNumber().equalsIgnoreCase(flightNumber))
                            .findFirst().orElse(null);
                    if (flightToBook != null) {
                        Reservation reservation = service.bookFlight(name, flightToBook, seats);
                        if (reservation != null) {
                            System.out.println("Booking successful: " + reservation);
                        }
                    } else {
                        System.out.println("Flight not found.");
                    }
                    scanner.nextLine(); // consume newline
                    break;
                case 3:
                    System.out.print("Enter your name: ");
                    String custName = scanner.nextLine();
                    List<Reservation> resList = service.getReservationsByCustomer(custName);
                    if (resList.isEmpty()) {
                        System.out.println("No reservations found.");
                    } else {
                        resList.forEach(System.out::println);
                    }
                    break;
                case 4:
                    System.out.println("Exiting. Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
