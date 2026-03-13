package airline.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an aircraft owned or hired by the airline.
 */
public class Aircraft {
    private String              name;
    private String              model;
    private int                 manufacturingYear;
    private List<Seat>          seats;
    private List<FlightInstance> flights;

    public Aircraft(String name, String model, int manufacturingYear) {
        this.name              = name;
        this.model             = model;
        this.manufacturingYear = manufacturingYear;
        this.seats             = new ArrayList<>();
        this.flights           = new ArrayList<>();
    }

    // Getters
    public String getName()             { return name; }
    public String getModel()            { return model; }
    public int    getManufacturingYear(){ return manufacturingYear; }

    public List<Seat> getSeats() {
        return new ArrayList<>(seats);
    }

    public List<FlightInstance> getFlights() {
        return new ArrayList<>(flights);
    }

    // Business methods
    public void addSeat(Seat seat) {
        if (seat != null) seats.add(seat);
    }

    public void addFlightInstance(FlightInstance fi) {
        if (fi != null && !flights.contains(fi)) flights.add(fi);
    }

    public int getTotalSeats() { return seats.size(); }

    @Override
    public String toString() {
        return "Aircraft{name='" + name + "', model='" + model
               + "', year=" + manufacturingYear + ", seats=" + seats.size() + "}";
    }
}
