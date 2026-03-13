package airline.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an airport. Flights depart from and arrive at airports.
 */
public class Airport {
    private String       name;
    private Address      address;
    private String       code;          // IATA code, e.g. "JFK"
    private List<Flight> flights;

    public Airport(String name, Address address, String code) {
        this.name    = name;
        this.address = address;
        this.code    = code;
        this.flights = new ArrayList<>();
    }

    // Getters
    public String  getName()    { return name; }
    public Address getAddress() { return address; }
    public String  getCode()    { return code; }

    public List<Flight> getFlights() {
        return new ArrayList<>(flights);
    }

    // Business methods
    public void addFlight(Flight flight) {
        if (flight != null && !flights.contains(flight)) {
            flights.add(flight);
        }
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }

    @Override
    public String toString() {
        return "Airport{name='" + name + "', code='" + code + "'}";
    }
}
