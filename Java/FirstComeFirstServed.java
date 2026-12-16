public class FirstComeFirstServed implements PriorityPolicy {
    public boolean isEligible(Customer customer, boolean hasId) {
        return false;
    }
}