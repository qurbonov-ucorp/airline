package airline.model;

/**
 * Abstract base class for all people who interact with the system.
 * Demonstrates inheritance – the foundation of polymorphism in this design.
 */
public abstract class Person {
    private String  name;
    private Address address;
    private String  email;
    private String  phone;
    private Account account;

    public Person(String name, Address address, String email,
                  String phone, Account account) {
        this.name    = name;
        this.address = address;
        this.email   = email;
        this.phone   = phone;
        this.account = account;
    }

    // Getters
    public String  getName()    { return name; }
    public Address getAddress() { return address; }
    public String  getEmail()   { return email; }
    public String  getPhone()   { return phone; }
    public Account getAccount() { return account; }

    // Setters
    public void setName(String name)       { this.name = name; }
    public void setAddress(Address addr)   { this.address = addr; }
    public void setEmail(String email)     { this.email = email; }
    public void setPhone(String phone)     { this.phone = phone; }
    public void setAccount(Account acct)   { this.account = acct; }

    /**
     * Polymorphic method – each concrete subclass describes its role.
     */
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + "{name='" + name + "', email='" + email + "'}";
    }
}
