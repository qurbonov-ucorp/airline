package airline;

import airline.enums.*;
import airline.model.*;
import airline.notification.*;
import airline.payment.*;

import java.util.Date;
import java.util.List;

/**
 * Main entry point – demonstrates all major classes and polymorphic behaviour.
 *
 * Topics illustrated:
 *  1. Inheritance hierarchy  (Person → Customer / Admin / Pilot / Crew)
 *  2. Method overriding      (getRole(), makeTransaction(), send())
 *  3. Runtime polymorphism   (Payment reference → CreditCard / Cash / Check)
 *  4. Abstract classes       (Payment, Notification, Person)
 */
public class Main {

    public static void main(String[] args) {

        separator("1. SETUP – Airline, Airports, Aircraft");

        // --- Airline ---
        Airline airline = new Airline("Uzbekistan Airways", "HY");
        System.out.println("Created: " + airline);

        // --- Airports ---
        Address tasAddress = new Address("1 Airport Rd", "Tashkent", "TAS", "100000", "Uzbekistan");
        Address istAddress = new Address("Tayakadın", "Istanbul", "IST", "34283", "Turkey");

        Airport tashkent = new Airport("Tashkent International", tasAddress, "TAS");
        Airport istanbul = new Airport("Istanbul Airport",        istAddress, "IST");
        System.out.println("Airports: " + tashkent + ", " + istanbul);

        // --- Aircraft ---
        Aircraft aircraft = new Aircraft("Boeing 787 Dreamliner", "787-9", 2022);

        // Add seats (economy + business sample)
        for (int i = 1; i <= 5; i++) {
            aircraft.addSeat(new Seat("E" + i, SeatType.REGULAR,    SeatClass.ECONOMY));
        }
        for (int i = 1; i <= 2; i++) {
            aircraft.addSeat(new Seat("B" + i, SeatType.REGULAR,    SeatClass.BUSINESS));
        }
        System.out.println("Aircraft: " + aircraft);
        airline.addAircraft(aircraft);

        // --- Flight ---
        Flight flight = new Flight("HY101", tashkent, istanbul, 210);
        airline.addFlight(flight);
        System.out.println("Flight added: " + flight);

        // --- Flight Instance ---
        Date depTime = new Date(System.currentTimeMillis() + 86_400_000L); // tomorrow
        FlightInstance instance = new FlightInstance(depTime, aircraft);
        instance.setGate("A7");
        flight.addFlightSchedule(instance);
        System.out.println("Instance: " + instance);

        // ── FlightSeats for this instance ──────────────────────────────────────
        FlightSeat seatE1 = new FlightSeat("E1", SeatType.REGULAR, SeatClass.ECONOMY,  250.00);
        FlightSeat seatE2 = new FlightSeat("E2", SeatType.REGULAR, SeatClass.ECONOMY,  250.00);
        FlightSeat seatB1 = new FlightSeat("B1", SeatType.REGULAR, SeatClass.BUSINESS, 750.00);


        separator("2. CUSTOMER & PASSENGER");

        Account custAccount = new Account("C001", "pass1234");
        Address custAddress = new Address("12 Navoi St", "Tashkent", "TAS", "100011", "Uzbekistan");
        Customer customer   = new Customer("Amir Karimov", custAddress,
                                           "amir@example.com", "+998901234567",
                                           custAccount, "FF-88821");
        System.out.println("Customer: " + customer);
        System.out.println("Role (polymorphic getRole()): " + customer.getRole());

        Passenger p1 = new Passenger("Amir Karimov",  "UZ1234567", new Date());
        Passenger p2 = new Passenger("Sarvar Yusupov", "UZ7654321", new Date());
        System.out.println("Passengers: " + p1 + ", " + p2);


        separator("3. ITINERARY & RESERVATION");

        Itinerary itinerary = new Itinerary(custAccount.getId(), tashkent, istanbul);
        itinerary.makeReservation("RES-001", instance);

        // Retrieve and assign seats
        FlightReservation reservation =
                FlightReservation.fetchReservationDetails("RES-001");
        assert reservation != null;

        reservation.assignSeat(p1, seatE1);
        reservation.assignSeat(p2, seatE2);

        customer.addItinerary(itinerary);
        System.out.println("Itinerary: " + itinerary);
        System.out.println("Reservation: " + reservation);
        System.out.println("Passengers on reservation: " + reservation.getPassengers());


        separator("4. POLYMORPHISM – Payment (makeTransaction())");

        // Declare as the abstract type – runtime dispatch decides behaviour
        Payment creditPayment = new CreditCardTransaction(
                500.00, "Amir Karimov", "4111111111111234", "12/28");
        Payment cashPayment   = new CashTransaction(500.00, 600.00);
        Payment checkPayment  = new CheckTransaction(500.00, "Kapitalbank", "CHK-9900");

        Payment[] payments = { creditPayment, cashPayment, checkPayment };

        for (Payment p : payments) {
            System.out.println("\n-- " + p.getClass().getSimpleName() + " --");
            p.makeTransaction();                 // polymorphic call
            System.out.println("Status after: " + p.getStatus());
        }

        // Demonstrate refund
        System.out.println();
        creditPayment.refund();


        separator("5. POLYMORPHISM – Notifications (send())");

        Address postalAddr = new Address("12 Navoi St", "Tashkent", "TAS", "100011", "Uzbekistan");

        // Abstract reference → concrete subclass at runtime
        Notification[] notifications = {
            new EmailNotification(
                    "Your reservation RES-001 is confirmed. Flight HY101 departs tomorrow.",
                    "amir@example.com"),
            new SmsNotification(
                    "RES-001 confirmed. Gate A7. Bon voyage!",
                    "+998901234567"),
            new PostalNotification(
                    "Please find your ticket enclosed for flight HY101.",
                    postalAddr)
        };

        for (Notification n : notifications) {
            System.out.println();
            n.send();    // polymorphic call – each subclass delivers via its own channel
        }


        separator("6. FLIGHT STATUS UPDATE & CANCELLATION FLOW");

        instance.updateStatus(FlightStatus.IN_AIR);
        System.out.println("Updated: " + instance);

        // Attempt to cancel an in-air flight (should be rejected)
        instance.cancel();

        // Reset to SCHEDULED and cancel properly
        instance.updateStatus(FlightStatus.SCHEDULED);
        instance.cancel();
        System.out.println("After cancel: " + instance);


        separator("7. RESERVATION CANCELLATION WITH REFUND");

        // Customer cancels; we issue refund via polymorphic refund()
        reservation.cancel();
        cashPayment.refund();


        separator("DEMO COMPLETE");
        System.out.println("All major classes exercised. "
                + "Polymorphism demonstrated via Payment, Notification, and Person hierarchies.");
    }

    // ── Helper ────────────────────────────────────────────────────────────────
    private static void separator(String title) {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("  " + title);
        System.out.println("═".repeat(60));
    }
}
