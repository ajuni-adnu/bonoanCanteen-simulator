abstract class Customer {

    private String name;
    private boolean pwd;
    private boolean senior;
    private boolean hasPwdId;
    private boolean hasSeniorId;
    private int partySize;
    private int currentFloor;

    private double cashBalance;
    private double gcashBalance;
    private double mayaBalance;

    private Order currentOrder;
    private boolean seated;

    Customer(String name, boolean pwd, boolean senior, boolean hasPwdId, boolean hasSeniorId,
             int partySize, int currentFloor,
             double cashBalance, double gcashBalance, double mayaBalance) {
        this.name = name;
        this.pwd = pwd;
        this.senior = senior;
        this.hasPwdId = hasPwdId;
        this.hasSeniorId = hasSeniorId;
        this.partySize = partySize;
        this.currentFloor = currentFloor;
        this.cashBalance = cashBalance;
        this.gcashBalance = gcashBalance;
        this.mayaBalance = mayaBalance;
    }

    public abstract String getClassification();

    public String getName() { return name; }
    public boolean isPwd() { return pwd; }
    public boolean isSenior() { return senior; }
    public boolean hasPwdId() { return hasPwdId; }
    public boolean hasSeniorId() { return hasSeniorId; }
    public int getPartySize() { return partySize; }
    public int getCurrentFloor() { return currentFloor; }
    public double getCashBalance() { return cashBalance; }
    public double getGcashBalance() { return gcashBalance; }
    public double getMayaBalance() { return mayaBalance; }
    public Order getCurrentOrder() { return currentOrder; }
    public boolean isSeated() { return seated; }

    public void setCurrentFloor(int floor) { this.currentFloor = floor; }
    public void setCurrentOrder(Order order) { this.currentOrder = order; }
    public void setSeated(boolean seated) { this.seated = seated; }
    public void setCashBalance(double b) { this.cashBalance = b; }
    public void setGcashBalance(double b) { this.gcashBalance = b; }
    public void setMayaBalance(double b) { this.mayaBalance = b; }
}

class Student extends Customer {
    Student(String name, boolean pwd, boolean senior, boolean hasPwdId, boolean hasSeniorId,
            int partySize, int currentFloor,
            double cashBalance, double gcashBalance, double mayaBalance) {
        super(name, pwd, senior, hasPwdId, hasSeniorId, partySize, currentFloor,
              cashBalance, gcashBalance, mayaBalance);
    }
    public String getClassification() { return "Student"; }
}

class Faculty extends Customer {
    Faculty(String name, boolean pwd, boolean senior, boolean hasPwdId, boolean hasSeniorId,
            int partySize, int currentFloor,
            double cashBalance, double gcashBalance, double mayaBalance) {
        super(name, pwd, senior, hasPwdId, hasSeniorId, partySize, currentFloor,
              cashBalance, gcashBalance, mayaBalance);
    }
    public String getClassification() { return "Faculty"; }
}

class OtherCustomer extends Customer {
    OtherCustomer(String name, boolean pwd, boolean senior, boolean hasPwdId, boolean hasSeniorId,
                  int partySize, int currentFloor,
                  double cashBalance, double gcashBalance, double mayaBalance) {
        super(name, pwd, senior, hasPwdId, hasSeniorId, partySize, currentFloor,
              cashBalance, gcashBalance, mayaBalance);
    }
    public String getClassification() { return "Other"; }
}