package airline.staff;

import airline.model.Account;
import airline.model.Address;
import airline.model.Aircraft;
import airline.model.Flight;
import airline.model.FlightInstance;
import airline.model.Person;
import java.util.ArrayList;
import java.util.List;

// ─────────────────────────────────────────────────────────────────────────────
// Admin
// ─────────────────────────────────────────────────────────────────────────────

/**
 * Admin can manage flights, aircraft, and users.
 * Extends Person – demonstrates polymorphism via getRole().
 */
class Admin extends Person {
    public Admin(String name, Address address, String email,
                 String phone, Account account) {
        super(name, address, email, phone, account);
    }

    /**
     * Adds a new aircraft to the airline fleet.
     */
    public boolean addAircraft(Aircraft aircraft, List<Aircraft> fleet) {
        if (aircraft == null || fleet == null) return false;
        fleet.add(aircraft);
        System.out.println("[Admin] Aircraft '" + aircraft.getName() + "' added to fleet.");
        return true;
    }

    /**
     * Adds a new flight to the system.
     */
    public boolean addFlight(Flight flight, List<Flight> flights) {
        if (flight == null || flights == null) return false;
        flights.add(flight);
        System.out.println("[Admin] Flight " + flight.getFlightNumber() + " added.");
        return true;
    }

    /**
     * Blocks a user account (e.g., for fraud or policy violations).
     */
    public boolean blockUser(Account account) {
        if (account == null) return false;
        account.setStatus(airline.enums.AccountStatus.BLOCKED);
        System.out.println("[Admin] Account " + account.getId() + " blocked.");
        return true;
    }

    @Override
    public String getRole() { return "Admin"; }
}

// ─────────────────────────────────────────────────────────────────────────────
// Pilot
// ─────────────────────────────────────────────────────────────────────────────

/**
 * Pilot is assigned to FlightInstances.
 * Extends Person – another polymorphic subclass.
 */
class Pilot extends Person {
    private List<FlightInstance> assignedFlights;

    public Pilot(String name, Address address, String email,
                 String phone, Account account) {
        super(name, address, email, phone, account);
        this.assignedFlights = new ArrayList<>();
    }

    public List<FlightInstance> getFlights() {
        return new ArrayList<>(assignedFlights);
    }

    public void assignFlight(FlightInstance fi) {
        if (fi != null && !assignedFlights.contains(fi)) {
            assignedFlights.add(fi);
            System.out.println("[Pilot] " + getName() + " assigned to flight departing "
                    + fi.getDepartureTime());
        }
    }

    @Override
    public String getRole() { return "Pilot"; }
}

// ─────────────────────────────────────────────────────────────────────────────
// Crew
// ─────────────────────────────────────────────────────────────────────────────

/**
 * Crew member is assigned to FlightInstances.
 * Extends Person.
 */
class Crew extends Person {
    private List<FlightInstance> assignedFlights;

    public Crew(String name, Address address, String email,
                String phone, Account account) {
        super(name, address, email, phone, account);
        this.assignedFlights = new ArrayList<>();
    }

    public List<FlightInstance> getFlights() {
        return new ArrayList<>(assignedFlights);
    }

    public void assignFlight(FlightInstance fi) {
        if (fi != null && !assignedFlights.contains(fi)) {
            assignedFlights.add(fi);
            System.out.println("[Crew] " + getName() + " assigned to flight departing "
                    + fi.getDepartureTime());
        }
    }

    @Override
    public String getRole() { return "Crew"; }
}

// ─────────────────────────────────────────────────────────────────────────────
// FrontDeskOfficer
// ─────────────────────────────────────────────────────────────────────────────

/**
 * Front Desk Officer can create itineraries and manage reservations on behalf of customers.
 * Extends Person.
 */
class FrontDeskOfficer extends Person {
    public FrontDeskOfficer(String name, Address address, String email,
                            String phone, Account account) {
        super(name, address, email, phone, account);
    }

    /**
     * Creates a new itinerary on behalf of a customer.
     *
     * @return true if the itinerary was successfully created
     */
    public boolean createItinerary(airline.model.Customer customer,
                                   airline.model.Itinerary itinerary) {
        if (customer == null || itinerary == null) return false;
        customer.addItinerary(itinerary);
        System.out.println("[FrontDeskOfficer] Itinerary created for customer: "
                + customer.getName());
        return true;
    }

    @Override
    public String getRole() { return "FrontDeskOfficer"; }
}
