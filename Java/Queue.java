
import java.util.ArrayList;

public class Queue {

    private ArrayList<Customer> regular = new ArrayList<>();
    private ArrayList<Customer> priority = new ArrayList<>();

    public void enqueue(Customer customer, boolean priorityLane) {
        if (priorityLane) {
            priority.add(customer);
        } else {
            regular.add(customer);
        }
    }

    public Customer peek(boolean priorityLane) {
        ArrayList<Customer> lane = priorityLane ? priority : regular;

        return lane.isEmpty() ? null : lane.get(0);
    }

    public Customer dequeue(boolean priorityLane) {
        ArrayList<Customer> lane = priorityLane ? priority : regular;

        return lane.isEmpty() ? null : lane.remove(0);
    }

    public int length() {
        return regular.size() + priority.size();
    }

    public int regularLength() {
        return regular.size();
    }

    public int priorityLength() {
        return priority.size();
    }

    public int positionOf(Customer customer) {

        if (priority.contains(customer)) {
            return priority.indexOf(customer) + 1;
        }

        if (regular.contains(customer)) {
            return priority.size() + regular.indexOf(customer) + 1;
        }

        return 0;
    }

    public boolean isEmpty() {
        return regular.isEmpty() && priority.isEmpty();
    }

    public Customer processNextCustomer() {

        if (!priority.isEmpty()) {
            return priority.remove(0);
        }

        if (!regular.isEmpty()) {
            return regular.remove(0);
        }

        return null;
    }

    public boolean isNext(Customer customer) {

        if (!priority.isEmpty()) {
            return priority.get(0) == customer;
        }

        return !regular.isEmpty() && regular.get(0) == customer;
    }

    public void clearQueue() {
        while (!isEmpty()) {
            processNextCustomer();
        }
    }
}
