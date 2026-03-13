package airline.model;

import java.util.Date;

/**
 * Represents a recurring weekly flight schedule.
 * dayOfWeek: 1 = Monday … 7 = Sunday (ISO-8601 convention).
 */
public class WeeklySchedule {
    private int  dayOfWeek;      // 1–7
    private Date departureTime;  // only the time portion is meaningful

    public WeeklySchedule(int dayOfWeek, Date departureTime) {
        if (dayOfWeek < 1 || dayOfWeek > 7) {
            throw new IllegalArgumentException("dayOfWeek must be between 1 and 7.");
        }
        this.dayOfWeek     = dayOfWeek;
        this.departureTime = departureTime;
    }

    // Getters
    public int  getDayOfWeek()     { return dayOfWeek; }
    public Date getDepartureTime() { return departureTime; }

    // Setters
    public void setDayOfWeek(int dayOfWeek)        { this.dayOfWeek = dayOfWeek; }
    public void setDepartureTime(Date departureTime){ this.departureTime = departureTime; }

    @Override
    public String toString() {
        return "WeeklySchedule{day=" + dayOfWeek + ", departure=" + departureTime + "}";
    }
}
