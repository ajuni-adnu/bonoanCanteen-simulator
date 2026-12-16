
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SimulationClock {

    private LocalDateTime currentTime;
    private boolean demoMode;

    public SimulationClock(LocalDateTime startTime) {
        this.currentTime = startTime;
        this.demoMode = false;
    }

    public void setTime(int month, int day, int hour, int minute) {
        currentTime = LocalDateTime.of(
                currentTime.getYear(),
                month,
                1,
                0,
                0
        ).plusDays(day - 1)
         .plusHours(hour)
         .plusMinutes(minute);
    }

    public LocalDateTime now() {
        return currentTime;
    }

    public LocalTime getLocalTime() {
        return currentTime.toLocalTime();
    }

    public DayOfWeek getDay() {
        return currentTime.getDayOfWeek();
    }

    public void advance(int minutes) {
        currentTime = currentTime.plusMinutes(minutes);
    }

    public void tick() {
        currentTime = currentTime.plusMinutes(demoMode ? 5 : 1);
    }

    public void setDemoMode(boolean on) {
        this.demoMode = on;
    }

    public boolean isDemoMode() {
        return demoMode;
    }

    public String display() {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy  hh:mm a");

        return currentTime.format(formatter)
                + (demoMode ? "  [Demo]" : "");
    }
}

