public interface PriorityPolicy {
    boolean isEligible(Customer customer, boolean hasId);
}