package airline.model;

import java.util.ArrayList;
import java.util.List;

/**
 * A Customer extends Person and can create/view itineraries.
 * Polymorphism: overrides getRole() from Person.
 */
public class Customer extends Person {
    private String         frequentFlyerNumber;
    private List<Itinerary> itineraries;

    public Customer(String name, Address address, String email,
                    String phone, Account account, String frequentFlyerNumber) {
        super(name, address, email, phone, account);
        this.frequentFlyerNumber = frequentFlyerNumber;
        this.itineraries         = new ArrayList<>();
    }

    // Getters
    public String getFrequentFlyerNumber() { return frequentFlyerNumber; }

    public List<Itinerary> getItineraries() {
        return new ArrayList<>(itineraries);   // defensive copy
    }

    // Business methods
    public void addItinerary(Itinerary itinerary) {
        if (itinerary != null) {
            itineraries.add(itinerary);
        }
    }

    public boolean cancelItinerary(String reservationNumber) {
        for (Itinerary it : itineraries) {
            if (it.cancelReservation(reservationNumber)) {
                System.out.println("Reservation " + reservationNumber + " cancelled.");
                return true;
            }
        }
        System.out.println("Reservation " + reservationNumber + " not found.");
        return false;
    }

    @Override
    public String getRole() { return "Customer"; }
}
