package airline.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a flight route operated by the airline.
 * A Flight has many FlightInstances (actual occurrences).
 */
public class Flight {
    private String               flightNumber;
    private Airport              departure;
    private Airport              arrival;
    private int                  durationInMinutes;
    private List<WeeklySchedule> weeklySchedules;
    private List<CustomSchedule> customSchedules;
    private List<FlightInstance> flightInstances;

    public Flight(String flightNumber, Airport departure,
                  Airport arrival, int durationInMinutes) {
        this.flightNumber      = flightNumber;
        this.departure         = departure;
        this.arrival           = arrival;
        this.durationInMinutes = durationInMinutes;
        this.weeklySchedules   = new ArrayList<>();
        this.customSchedules   = new ArrayList<>();
        this.flightInstances   = new ArrayList<>();
    }

    // Getters
    public String               getFlightNumber()      { return flightNumber; }
    public Airport              getDeparture()          { return departure; }
    public Airport              getArrival()            { return arrival; }
    public int                  getDurationInMinutes()  { return durationInMinutes; }

    public List<WeeklySchedule> getWeeklySchedules()   { return new ArrayList<>(weeklySchedules); }
    public List<CustomSchedule> getCustomSchedules()   { return new ArrayList<>(customSchedules); }
    public List<FlightInstance> getFlightInstances()   { return new ArrayList<>(flightInstances); }

    // Business methods
    public void addWeeklySchedule(WeeklySchedule ws) {
        if (ws != null) weeklySchedules.add(ws);
    }

    public void addCustomSchedule(CustomSchedule cs) {
        if (cs != null) customSchedules.add(cs);
    }

    public FlightInstance addFlightSchedule(FlightInstance instance) {
        if (instance != null) {
            flightInstances.add(instance);
            System.out.println("Flight instance added for flight: " + flightNumber);
        }
        return instance;
    }

    public boolean addFlightSchedule(WeeklySchedule schedule, Aircraft aircraft) {
        if (schedule == null || aircraft == null) return false;
        FlightInstance fi = new FlightInstance(schedule.getDepartureTime(), aircraft);
        flightInstances.add(fi);
        weeklySchedules.add(schedule);
        return true;
    }

    @Override
    public String toString() {
        return "Flight{" + flightNumber + " " + departure.getCode()
               + " -> " + arrival.getCode()
               + ", duration=" + durationInMinutes + " min}";
    }
}
