import java.time.DayOfWeek;
import java.time.LocalTime;

public class KuyasPlatter extends Store {

    public KuyasPlatter() {
        super("Kuya's Platter", 1, LocalTime.of(5, 0), LocalTime.of(18, 30), 2.0, 0.05);

        openDays = new DayOfWeek[] {
            DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY
        };
        orderingMethod = "Verbal";
        acceptedPayments = new String[] { "Cash", "GCash", "Maya" };
        priorityPolicy = new PriorityLanePolicy(true, true, false, "not-needed-if-obvious");
        discountRate = 0.20;
        discountForPwd = true;
        discountForSenior = true;

        menu = new MenuItem[] {
            new MenuItem("Hungarian sausage", 75),
            new MenuItem("Fried egg", 15),
            new MenuItem("Palabok", 35),
            new MenuItem("Chicken curry", 75),
            new MenuItem("Rice", 15),
            new MenuItem("Nestea apple", 25)
        };
    }
}