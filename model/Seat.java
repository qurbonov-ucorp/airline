package airline.model;

import airline.enums.SeatClass;
import airline.enums.SeatType;

/**
 * Represents a physical seat on an aircraft.
 */
public class Seat {
    private String    seatNumber;
    private SeatType  type;
    private SeatClass seatClass;

    public Seat(String seatNumber, SeatType type, SeatClass seatClass) {
        this.seatNumber = seatNumber;
        this.type       = type;
        this.seatClass  = seatClass;
    }

    // Getters
    public String    getSeatNumber() { return seatNumber; }
    public SeatType  getSeatType()   { return type; }
    public SeatClass getSeatClass()  { return seatClass; }

    // Setters
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public void setType(SeatType type)           { this.type = type; }
    public void setSeatClass(SeatClass sc)       { this.seatClass = sc; }

    @Override
    public String toString() {
        return "Seat{" + seatNumber + ", " + type + ", " + seatClass + "}";
    }
}
