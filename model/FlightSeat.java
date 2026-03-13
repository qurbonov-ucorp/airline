package airline.model;

import airline.enums.SeatClass;
import airline.enums.SeatType;

/**
 * A FlightSeat extends Seat with pricing for a specific flight instance.
 * Demonstrates inheritance and method overriding (polymorphism).
 */
public class FlightSeat extends Seat {
    private double fare;
    private String reservationNumber;   // tracks which reservation holds this seat

    public FlightSeat(String seatNumber, SeatType type, SeatClass seatClass, double fare) {
        super(seatNumber, type, seatClass);
        this.fare = fare;
    }

    // Getters
    public double getFare()              { return fare; }
    public String getReservationNumber() { return reservationNumber; }

    // Setters
    public void setFare(double fare)                     { this.fare = fare; }
    public void setReservationNumber(String resNumber)   { this.reservationNumber = resNumber; }

    public boolean isReserved() {
        return reservationNumber != null && !reservationNumber.isEmpty();
    }

    @Override
    public String toString() {
        return "FlightSeat{" + getSeatNumber() + ", class=" + getSeatClass()
               + ", fare=$" + fare + ", reserved=" + isReserved() + "}";
    }
}
