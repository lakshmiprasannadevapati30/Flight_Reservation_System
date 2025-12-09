# Flight_Reservation_System

A simple Java-based flight reservation system that allows users to search for flights, book seats, and view reservations.

## Features

- **Flight and Reservation classes** for managing flight data and bookings.
- **FlightService**: handles searching flights and booking reservations.
- **Console-based interface** for user interaction.
- **JUnit 5 unit tests** for validating booking logic and search functionality.

   Clone the repository:
```bash
git clone https://github.com/lakshmiprasannadevapati30/Flight_Reservation_System.git
Open the project in IntelliJ IDEA.
Run the main class:FlightReservationApp.java
Use the console menu to search flights, book flights, and view reservations.
Running Tests
Tests are located in src/test/java.
Right-click the test class in IntelliJ → Run 'FlightServiceTest'.
Design Decisions

In-Memory Storage: Used List to store flights and reservations for simplicity. Can be replaced by a database in the future.

Separation of Concerns: Flight, Reservation, and FlightService classes separate data, logic, and services.

Console Interface: Simple CLI for demonstration; can be extended to GUI or REST API.

Real-Life Considerations

Booking Validation: Prevents overbooking by checking available seats.

Unit Tests: Ensures robustness and handles edge cases like booking more seats than available.

Scalability: The service layer design allows adding features like cancellation, multi-user support, or cloud integration.

Remote Work Readiness: Classes and service are modular, allowing easy testing and collaboration in a distributed team.
