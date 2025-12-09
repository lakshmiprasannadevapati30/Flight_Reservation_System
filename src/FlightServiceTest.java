import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class FlightServiceTest {
    private FlightService service;
    private Flight flight;

    @BeforeEach
    void setup() {
        service = new FlightService();
        flight = new Flight("TEST123", "Boston", LocalDateTime.of(2025, 12, 20, 10, 0), 10);
        service.searchFlights("", LocalDateTime.now()); // pre-populate flights
    }

    @Test
    void testBookingSuccess() {
        Reservation res = service.bookFlight("John", flight, 5);
        assertNotNull(res);
        assertEquals(5, res.getSeatsBooked());
        assertEquals(5, flight.getAvailableSeats());
    }

    @Test
    void testBookingFailureDueToSeats() {
        Reservation res = service.bookFlight("Jane", flight, 15);
        assertNull(res);
    }

    @Test
    void testSearchNoFlights() {
        assertTrue(service.searchFlights("Nonexistent", LocalDateTime.now()).isEmpty());
    }
}
