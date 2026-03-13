package airline.model;

import airline.enums.FlightStatus;
import java.util.Date;

/**
 * A FlightInstance is one concrete occurrence of a Flight on a specific date/time.
 * e.g. BA212 on 2026-03-20 at 10:30 is one instance.
 */
public class FlightInstance {
    private Date         departureTime;
    private String       gate;
    private FlightStatus status;
    private Aircraft     aircraft;

    public FlightInstance(Date departureTime, Aircraft aircraft) {
        this.departureTime = departureTime;
        this.aircraft      = aircraft;
        this.status        = FlightStatus.SCHEDULED;
    }

    // Getters
    public Date         getDepartureTime() { return departureTime; }
    public String       getGate()          { return gate; }
    public FlightStatus getStatus()        { return status; }
    public Aircraft     getAircraft()      { return aircraft; }

    // Setters
    public void setDepartureTime(Date departureTime) { this.departureTime = departureTime; }
    public void setGate(String gate)                 { this.gate = gate; }
    public void setAircraft(Aircraft aircraft)       { this.aircraft = aircraft; }

    /**
     * Cancels this flight instance.
     * @return true if successfully cancelled.
     */
    public boolean cancel() {
        if (status == FlightStatus.DEPARTED || status == FlightStatus.LANDED
                || status == FlightStatus.ARRIVED) {
            System.out.println("Cannot cancel a flight that has already departed or arrived.");
            return false;
        }
        this.status = FlightStatus.CANCELLED;
        System.out.println("Flight instance cancelled. Gate: " + gate);
        return true;
    }

    /**
     * Updates the status of this flight instance.
     * Demonstrates polymorphic behavior via method overloading in subclasses if extended.
     *
     * @param status the new FlightStatus
     */
    public void updateStatus(FlightStatus status) {
        System.out.println("Status updated: " + this.status + " -> " + status);
        this.status = status;
    }

    @Override
    public String toString() {
        return "FlightInstance{departure=" + departureTime
               + ", gate='" + gate + "', status=" + status + "}";
    }
}
