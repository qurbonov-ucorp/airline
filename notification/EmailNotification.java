package airline.notification;

/**
 * Sends a notification via email.
 * Extends Notification – demonstrates runtime polymorphism.
 */
public class EmailNotification extends Notification {
    private String email;

    public EmailNotification(String content, String email) {
        super(content);
        this.email = email;
    }

    // Getter / setter
    public String getEmail()         { return email; }
    public void   setEmail(String e) { this.email = e; }

    /**
     * Simulates sending an email.
     * A real implementation would use JavaMail / SMTP.
     */
    @Override
    public boolean send() {
        if (email == null || !email.contains("@")) {
            System.out.println("EmailNotification failed: invalid email address '" + email + "'");
            return false;
        }
        System.out.println("📧  Email sent to [" + email + "]:");
        System.out.println("    " + getContent());
        return true;
    }

    @Override
    public String toString() {
        return "EmailNotification{to='" + email + "', " + super.toString() + "}";
    }
}
