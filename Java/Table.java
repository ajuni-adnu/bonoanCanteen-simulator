public class Table {
    private String id;
    private int floor;
    private int capacity;
    private int occupied;

    public Table(String id, int floor, int capacity, int occupied) {
        this.id = id;
        this.floor = floor;
        this.capacity = capacity;
        this.occupied = Math.min(occupied, capacity);
    }

    public boolean isAvailable() { return occupied < capacity; }
    public boolean isFull() { return occupied >= capacity; }
    public int getFreeSeats() { return capacity - occupied; }

    public boolean seat(int partySize) {
        if (partySize > getFreeSeats()) return false;
        occupied += partySize;
        return true;
    }

    public void release(int partySize) {
        occupied -= partySize;
        if (occupied < 0) occupied = 0;
    }

    public String getId() { return id; }
    public int getFloor() { return floor; }
    public int getCapacity() { return capacity; }
    public int getOccupied() { return occupied; }
    public String getStatus() { return isAvailable() ? "AVAILABLE" : "FULL"; }
}