package airline.notification;

import java.util.Date;

/**
 * Abstract base class for all notifications sent by the system.
 * Polymorphism: subclasses override send() to deliver via different channels.
 */
public abstract class Notification {
    private int    notificationId;
    private Date   createdOn;
    private String content;

    private static int idCounter = 0;

    public Notification(String content) {
        this.notificationId = ++idCounter;
        this.createdOn      = new Date();
        this.content        = content;
    }

    // Getters
    public int    getNotificationId() { return notificationId; }
    public Date   getCreatedOn()      { return createdOn; }
    public String getContent()        { return content; }

    // Setters
    public void setContent(String content) { this.content = content; }

    /**
     * Sends the notification via the channel specific to the subclass.
     * This is the polymorphic dispatch point.
     *
     * @return true if notification was sent successfully
     */
    public abstract boolean send();

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "{id=" + notificationId + ", sent=" + createdOn + "}";
    }
}
