import java.time.LocalTime;
import java.time.DayOfWeek;

public class NoodleHouse extends Store{
    
    public NoodleHouse(){
        super("NoodleHouse", 2, LocalTime.of(7,0), LocalTime.of(17,0), 2.0, 0.05);
    openDays = new DayOfWeek[] {
            DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
            DayOfWeek.THURSDAY, DayOfWeek.FRIDAY
        };
        orderingMethod = "Verbal";
        acceptedPayments = new String[] { "Cash", "GCash", "Bank/Transfer"};
        priorityPolicy = new PriorityLanePolicy(true, false, true, "depends");
    
     menu = new MenuItem[]{
         new MenuItem("Sisig Silog", 85),
         new MenuItem("Tapsilog",85),
         new MenuItem("Hotsilog", 75),
         new MenuItem("Fried Noodle", 50),
         new MenuItem("Gulaman", 20)
     };
    }
}