import java.time.DayOfWeek;
import java.time.LocalTime;

public class KuyaKimCuisine extends Store {

    public KuyaKimCuisine() {
        super("Kuya Kim Cuisine", 2, LocalTime.of(7, 0), LocalTime.of(17, 0), 2.0, 0.05);

        openDays = new DayOfWeek[] {
            DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
            DayOfWeek.THURSDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY
        };
        scheduleAssumed = true;
        orderingMethod = "Written";
        acceptedPayments = new String[] { "Cash", "GCash" };
        priorityPolicy = new PriorityLanePolicy(true, false, true, "required");

        menu = new MenuItem[] {
            new MenuItem("Rice", 15),
            new MenuItem("Pinakbet", 50),
            new MenuItem("Carbonara", 35),
            new MenuItem("Adobo with tofu", 75),
            new MenuItem("Ginisang Sitaw", 50)
        };
    }
}