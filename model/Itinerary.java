package airline.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * An Itinerary groups multiple FlightReservations for a single customer journey.
 * A customer may have a multi-leg trip (e.g. TAS → IST → LHR) as one itinerary.
 */
public class Itinerary {
    private String                  customerId;
    private Airport                 startingAirport;
    private Airport                 finalAirport;
    private Date                    creationDate;
    private List<FlightReservation> reservations;

    public Itinerary(String customerId, Airport startingAirport, Airport finalAirport) {
        this.customerId      = customerId;
        this.startingAirport = startingAirport;
        this.finalAirport    = finalAirport;
        this.creationDate    = new Date();
        this.reservations    = new ArrayList<>();
    }

    // Getters
    public String  getCustomerId()       { return customerId; }
    public Airport getStartingAirport()  { return startingAirport; }
    public Airport getFinalAirport()     { return finalAirport; }
    public Date    getCreationDate()     { return creationDate; }

    public List<FlightReservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    /**
     * Adds a flight reservation leg to this itinerary.
     */
    public void addReservation(FlightReservation reservation) {
        if (reservation != null) {
            reservations.add(reservation);
            System.out.println("Reservation " + reservation.getReservationNumber()
                    + " added to itinerary.");
        }
    }

    /**
     * Creates and adds a new FlightReservation to this itinerary.
     *
     * @param reservationNumber unique reservation ID
     * @param flightInstance    the flight instance to reserve
     * @return true if reservation was successfully made
     */
    public boolean makeReservation(String reservationNumber, FlightInstance flightInstance) {
        if (reservationNumber == null || flightInstance == null) return false;
        FlightReservation reservation = new FlightReservation(reservationNumber, flightInstance);
        reservations.add(reservation);
        System.out.println("Reservation " + reservationNumber + " created in itinerary.");
        return true;
    }

    /**
     * Delegates payment to each reservation's associated logic.
     * In a full implementation this would call a PaymentProcessor.
     *
     * @return true if all payments succeeded
     */
    public boolean makePayment() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations to pay for.");
            return false;
        }
        // Confirm all reservations as a proxy for payment success
        boolean allSuccess = true;
        for (FlightReservation res : reservations) {
            boolean confirmed = res.confirm();
            if (!confirmed) allSuccess = false;
        }
        System.out.println("Payment processed for itinerary. Success: " + allSuccess);
        return allSuccess;
    }

    /**
     * Cancels a specific reservation within this itinerary by reservation number.
     *
     * @param reservationNumber the reservation to cancel
     * @return true if found and cancelled
     */
    public boolean cancelReservation(String reservationNumber) {
        for (FlightReservation res : reservations) {
            if (res.getReservationNumber().equals(reservationNumber)) {
                return res.cancel();
            }
        }
        return false;
    }

    /**
     * Cancels ALL reservations in this itinerary.
     */
    public boolean cancelAll() {
        if (reservations.isEmpty()) return false;
        reservations.forEach(FlightReservation::cancel);
        System.out.println("All reservations in itinerary cancelled.");
        return true;
    }

    @Override
    public String toString() {
        return "Itinerary{customer='" + customerId
                + "', " + startingAirport.getCode()
                + " -> " + finalAirport.getCode()
                + ", legs=" + reservations.size() + "}";
    }
}
