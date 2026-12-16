import java.time.DayOfWeek;
import java.time.LocalTime;

public class PutingBahayEatery extends Store {

    public PutingBahayEatery() {
        super("Puting Bahay Eatery", 1, LocalTime.of(6, 0), LocalTime.of(17, 30), 2.0, 0.05);

        openDays = new DayOfWeek[] {
            DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
            DayOfWeek.THURSDAY, DayOfWeek.FRIDAY
        };
        orderingMethod = "Verbal";
        acceptedPayments = new String[] { "Cash", "GCash", "Digital" };
        priorityPolicy = new FirstComeFirstServed();

        menu = new MenuItem[] {
            new MenuItem("Palabok", 35),
            new MenuItem("Milo", 35),
            new MenuItem("Lemon Juice", 10),
            new MenuItem("Macaroni Spaghetti", 35),
            new MenuItem("Yema", 12),
            new MenuItem("Carbonara", 35)
        };
    }
}