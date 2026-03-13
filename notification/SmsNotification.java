package airline.notification;

/**
 * Sends a notification via SMS.
 * Extends Notification – second concrete polymorphic subclass.
 */
public class SmsNotification extends Notification {
    private String phoneNumber;

    public SmsNotification(String content, String phoneNumber) {
        super(content);
        this.phoneNumber = phoneNumber;
    }

    // Getter / setter
    public String getPhoneNumber()         { return phoneNumber; }
    public void   setPhoneNumber(String p) { this.phoneNumber = p; }

    /**
     * Simulates sending an SMS via a gateway (e.g., Twilio).
     */
    @Override
    public boolean send() {
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            System.out.println("SmsNotification failed: phone number is missing.");
            return false;
        }
        System.out.println("📱  SMS sent to [" + phoneNumber + "]:");
        System.out.println("    " + getContent());
        return true;
    }

    @Override
    public String toString() {
        return "SmsNotification{to='" + phoneNumber + "', " + super.toString() + "}";
    }
}
