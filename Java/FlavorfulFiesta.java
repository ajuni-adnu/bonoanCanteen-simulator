import java.time.DayOfWeek;
import java.time.LocalTime;

public class FlavorfulFiesta extends Store {

    public FlavorfulFiesta() {
        super("Flavorful Fiesta", 2, LocalTime.of(4, 0), LocalTime.of(18, 0), 2.0, 0.05);

        openDays = new DayOfWeek[] {
            DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
            DayOfWeek.THURSDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY
        };
        orderingMethod = "Written";
        acceptedPayments = new String[] { "Cash", "GCash" };
        priorityPolicy = new PriorityLanePolicy(true, false, true, "depends");

        menu = new MenuItem[] {
            new MenuItem("Rice", 15),
            new MenuItem("Pinakbet", 50),
            new MenuItem("Carbonara", 100),
            new MenuItem("Adobo", 75),
            new MenuItem("Juice", 25)
        };
    }
}