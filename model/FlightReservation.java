package airline.model;

import airline.enums.ReservationStatus;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a reservation for one or more passengers on a specific FlightInstance.
 */
public class FlightReservation {
    private String                        reservationNumber;
    private FlightInstance                flight;
    private Map<Passenger, FlightSeat>    seatMap;
    private Date                          creationDate;
    private ReservationStatus             status;

    // Simulated in-memory store for fetchReservationDetails
    private static final Map<String, FlightReservation> reservationStore = new HashMap<>();

    public FlightReservation(String reservationNumber, FlightInstance flight) {
        this.reservationNumber = reservationNumber;
        this.flight            = flight;
        this.seatMap           = new HashMap<>();
        this.creationDate      = new Date();
        this.status            = ReservationStatus.REQUESTED;

        // Register in store
        reservationStore.put(reservationNumber, this);
    }

    // Getters
    public String            getReservationNumber() { return reservationNumber; }
    public FlightInstance    getFlight()             { return flight; }
    public Date              getCreationDate()       { return creationDate; }
    public ReservationStatus getStatus()             { return status; }

    public Map<Passenger, FlightSeat> getSeatMap() {
        return new HashMap<>(seatMap);   // defensive copy
    }

    // Business methods

    /**
     * Assigns a seat to a passenger for this reservation.
     */
    public boolean assignSeat(Passenger passenger, FlightSeat seat) {
        if (passenger == null || seat == null) return false;
        if (seat.isReserved()) {
            System.out.println("Seat " + seat.getSeatNumber() + " is already reserved.");
            return false;
        }
        seat.setReservationNumber(this.reservationNumber);
        seatMap.put(passenger, seat);
        System.out.println("Seat " + seat.getSeatNumber()
                + " assigned to " + passenger.getName());
        return true;
    }

    /**
     * Confirms this reservation.
     */
    public boolean confirm() {
        if (status == ReservationStatus.REQUESTED || status == ReservationStatus.PENDING) {
            this.status = ReservationStatus.CONFIRMED;
            System.out.println("Reservation " + reservationNumber + " confirmed.");
            return true;
        }
        System.out.println("Cannot confirm reservation in state: " + status);
        return false;
    }

    /**
     * Cancels this reservation.
     */
    public boolean cancel() {
        if (status == ReservationStatus.CANCELLED) {
            System.out.println("Reservation is already cancelled.");
            return false;
        }
        this.status = ReservationStatus.CANCELLED;
        // Free up all seats
        for (FlightSeat seat : seatMap.values()) {
            seat.setReservationNumber(null);
        }
        System.out.println("Reservation " + reservationNumber + " cancelled.");
        return true;
    }

    /**
     * Fetches a reservation by its number from the in-memory store.
     * In a real system this would query a database.
     */
    public static FlightReservation fetchReservationDetails(String reservationNumber) {
        FlightReservation res = reservationStore.get(reservationNumber);
        if (res == null) {
            System.out.println("No reservation found with number: " + reservationNumber);
        }
        return res;
    }

    public List<Passenger> getPassengers() {
        return new ArrayList<>(seatMap.keySet());
    }

    @Override
    public String toString() {
        return "FlightReservation{number='" + reservationNumber
                + "', status=" + status
                + ", passengers=" + seatMap.size() + "}";
    }
}
