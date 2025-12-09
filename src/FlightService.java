import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FlightService {
    private List<Flight> flights = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    // Add some flights for testing
    public FlightService() {
        flights.add(new Flight("AI101", "New York", LocalDateTime.of(2025, 12, 15, 10, 0), 50));
        flights.add(new Flight("AI102", "Los Angeles", LocalDateTime.of(2025, 12, 15, 15, 0), 30));
        flights.add(new Flight("AI103", "New York", LocalDateTime.of(2025, 12, 16, 12, 0), 20));
    }

    public List<Flight> searchFlights(String destination, LocalDateTime date) {
        return flights.stream()
                .filter(f -> f.getDestination().equalsIgnoreCase(destination)
                        && f.getDepartureTime().toLocalDate().equals(date.toLocalDate()))
                .collect(Collectors.toList());
    }

    public Reservation bookFlight(String customerName, Flight flight, int seats) {
        if (flight.getAvailableSeats() < seats) {
            System.out.println("Not enough seats available for booking.");
            return null;
        }
        flight.setAvailableSeats(flight.getAvailableSeats() - seats);
        Reservation reservation = new Reservation(customerName, flight, seats);
        reservations.add(reservation);
        return reservation;
    }

    public List<Reservation> getReservationsByCustomer(String customerName) {
        return reservations.stream()
                .filter(r -> r.getCustomerName().equalsIgnoreCase(customerName))
                .collect(Collectors.toList());
    }
}

