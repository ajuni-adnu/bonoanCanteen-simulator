import java.time.DayOfWeek;
import java.time.LocalTime;

public class MrdFoodStall extends Store {

    public MrdFoodStall() {
        super("MRD Food Stall", 1, LocalTime.of(7, 0), LocalTime.of(17, 0), 2.0, 0.05);

        openDays = new DayOfWeek[] {
            DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
            DayOfWeek.THURSDAY, DayOfWeek.FRIDAY
        };
        scheduleAssumed = true;
        orderingMethod = "Verbal";
        acceptedPayments = new String[] { "Cash", "GCash" };
        priorityPolicy = new FirstComeFirstServed();

        menu = new MenuItem[] {
            new MenuItem("Hungarian sausage", 75),
            new MenuItem("Fried egg", 15),
            new MenuItem("Egg Pie", 35),
            new MenuItem("Lemon Juice", 25),
            new MenuItem("Rice", 15),
            new MenuItem("Palabok", 35)
        };
    }
}