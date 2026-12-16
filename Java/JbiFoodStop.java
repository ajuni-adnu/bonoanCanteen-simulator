import java.time.DayOfWeek;
import java.time.LocalTime;

public class JbiFoodStop extends Store {

    public JbiFoodStop() {
        super("JBI Food Stop", 1, LocalTime.of(6, 0), LocalTime.of(18, 0), 2.0, 0.05);

        openDays = new DayOfWeek[] {
            DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
            DayOfWeek.THURSDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY
        };
        orderingMethod = "Verbal";
        acceptedPayments = new String[] { "Cash", "GCash", "Bank/Transfer" };
        priorityPolicy = new PriorityLanePolicy(false, true, true, "none");

        menu = new MenuItem[] {
            new MenuItem("Rice", 15),
            new MenuItem("Coffee Jelly", 25),
            new MenuItem("Waffle Hotdog", 35),
            new MenuItem("Maja Blanca", 25),
            new MenuItem("Grill Pork", 75)
        };
    }
}