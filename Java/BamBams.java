import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Vector;

public class BamBams extends Store {

    public BamBams() {
        super("Bam Bam's", 1, LocalTime.of(8, 0), LocalTime.of(19, 0), 2.0, 0.05);

        openDays = new DayOfWeek[] {
            DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
            DayOfWeek.THURSDAY, DayOfWeek.FRIDAY
        };
        
        orderingMethod = "Verbal";
        acceptedPayments = new String[] { "Cash","GCash" };
        priorityPolicy = new FirstComeFirstServed();

        menu = new MenuItem[] {
            new MenuItem("Chicken Burger", 35),
            new MenuItem("Fries and chicken", 35),
            new MenuItem("Yacult Lemon Juice", 25),
            new MenuItem("Burger steak", 50),
            new MenuItem("Big fries", 75),
            new MenuItem("Chicken With Rice", 65)
        };
    }
}