package airline.notification;

import airline.model.Address;

/**
 * Sends a notification via physical postal mail.
 * Extends Notification – third concrete polymorphic subclass.
 */
public class PostalNotification extends Notification {
    private Address address;

    public PostalNotification(String content, Address address) {
        super(content);
        this.address = address;
    }

    // Getter / setter
    public Address getAddress()           { return address; }
    public void    setAddress(Address a)  { this.address = a; }

    /**
     * Simulates dispatching a postal letter.
     */
    @Override
    public boolean send() {
        if (address == null) {
            System.out.println("PostalNotification failed: no address provided.");
            return false;
        }
        System.out.println("✉️   Postal letter dispatched to:");
        System.out.println("    " + address.toString());
        System.out.println("    Content: " + getContent());
        return true;
    }

    @Override
    public String toString() {
        return "PostalNotification{to='" + address + "', " + super.toString() + "}";
    }
}
