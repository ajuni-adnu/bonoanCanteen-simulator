import java.time.DayOfWeek;
import java.time.LocalTime;

public class CocinaGrill extends Store {

    public CocinaGrill() {
        super("Cocina Grill and Restaurant", 1, LocalTime.of(6, 0), LocalTime.of(18, 0), 1.5, 0.2);

        openDays = new DayOfWeek[] {
            DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
            DayOfWeek.THURSDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY
        };
        scheduleAssumed = true;
        orderingMethod = "Verbal";
        acceptedPayments = new String[] { "Cash", "GCash" };
        priorityPolicy = new FirstComeFirstServed();

        menu = new MenuItem[] {
            new MenuItem("Palabok", 35),
            new MenuItem("Gordon Blue", 75),
            new MenuItem("Adobo", 75),
            new MenuItem("Rice", 15),
            new MenuItem("Mango Shake", 50),
            new MenuItem("Nestea Apple", 25)
        };
    }
}