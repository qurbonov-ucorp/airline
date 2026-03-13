package airline.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Top-level entity representing the airline company.
 */
public class Airline {
    private String        name;
    private String        code;          // IATA airline code, e.g. "BA"
    private List<Flight>  flights;
    private List<Aircraft> aircrafts;

    public Airline(String name, String code) {
        this.name      = name;
        this.code      = code;
        this.flights   = new ArrayList<>();
        this.aircrafts = new ArrayList<>();
    }

    // Getters
    public String getName() { return name; }
    public String getCode() { return code; }

    public List<Flight>   getFlights()   { return new ArrayList<>(flights); }
    public List<Aircraft> getAircrafts() { return new ArrayList<>(aircrafts); }

    // Business methods
    public void addFlight(Flight flight) {
        if (flight != null && !flights.contains(flight)) {
            flights.add(flight);
            System.out.println("Flight " + flight.getFlightNumber() + " added to " + name);
        }
    }

    public boolean removeFlight(String flightNumber) {
        return flights.removeIf(f -> f.getFlightNumber().equals(flightNumber));
    }

    public void addAircraft(Aircraft aircraft) {
        if (aircraft != null && !aircrafts.contains(aircraft)) {
            aircrafts.add(aircraft);
            System.out.println("Aircraft " + aircraft.getName() + " added to fleet.");
        }
    }

    /**
     * Searches for flights between two airports.
     */
    public List<Flight> searchFlights(String departureCode, String arrivalCode) {
        List<Flight> results = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getDeparture().getCode().equalsIgnoreCase(departureCode)
                    && f.getArrival().getCode().equalsIgnoreCase(arrivalCode)) {
                results.add(f);
            }
        }
        return results;
    }

    @Override
    public String toString() {
        return "Airline{name='" + name + "', code='" + code
                + "', flights=" + flights.size() + "}";
    }
}
