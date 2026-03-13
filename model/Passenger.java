package airline.model;

import java.util.Date;

/**
 * Represents a passenger on a specific flight reservation.
 * Note: A Passenger is not necessarily a registered Customer.
 */
public class Passenger {
    private String name;
    private String passportNumber;
    private Date   dateOfBirth;

    public Passenger(String name, String passportNumber, Date dateOfBirth) {
        this.name           = name;
        this.passportNumber = passportNumber;
        this.dateOfBirth    = dateOfBirth;
    }

    // Getters
    public String getName()           { return name; }
    public Date   getDateOfBirth()    { return dateOfBirth; }

    public String getPassportNumber() {
        return this.passportNumber;
    }

    // Setters
    public void setName(String name)                     { this.name = name; }
    public void setPassportNumber(String passportNumber) { this.passportNumber = passportNumber; }
    public void setDateOfBirth(Date dateOfBirth)         { this.dateOfBirth = dateOfBirth; }

    @Override
    public String toString() {
        return "Passenger{name='" + name + "', passport='" + passportNumber + "'}";
    }
}
