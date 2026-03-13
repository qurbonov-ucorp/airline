package airline.model;

import java.util.Date;

/**
 * Represents a one-off, custom-dated flight schedule.
 */
public class CustomSchedule {
    private Date customDate;
    private Date departureTime;

    public CustomSchedule(Date customDate, Date departureTime) {
        this.customDate    = customDate;
        this.departureTime = departureTime;
    }

    // Getters
    public Date getCustomDate()     { return customDate; }
    public Date getDepartureTime()  { return departureTime; }

    // Setters
    public void setCustomDate(Date customDate)        { this.customDate = customDate; }
    public void setDepartureTime(Date departureTime)  { this.departureTime = departureTime; }

    @Override
    public String toString() {
        return "CustomSchedule{date=" + customDate + ", departure=" + departureTime + "}";
    }
}
