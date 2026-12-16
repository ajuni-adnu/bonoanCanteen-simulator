
import java.time.DayOfWeek;
import java.time.LocalTime;

public class Store {

    protected String name;
    protected int floor;
    protected LocalTime openingTime;
    protected LocalTime closingTime;
    protected double trafficWeight;
    protected double deliveryRate;
    protected MenuItem[] menu;

    protected DayOfWeek[] openDays;
    protected boolean scheduleAssumed;
    protected String orderingMethod;
    protected String[] acceptedPayments;
    protected double discountRate;
    protected boolean discountForPwd;
    protected boolean discountForSenior;
    protected PriorityPolicy priorityPolicy;

    private boolean isOpen = false;

    protected Queue queue;

    int quantitySold;
    protected double totalSales;
    protected int totalCustomers;
    protected int totalOrders;

    public Store(String name, int floor, LocalTime openingTime, LocalTime closingTime,
                 double trafficWeight, double deliveryRate) {

        this.name = name;
        this.floor = floor;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
        this.trafficWeight = trafficWeight;
        this.deliveryRate = deliveryRate;

        this.openDays = DayOfWeek.values();
        this.scheduleAssumed = false;
        this.orderingMethod = "Verbal";
        this.acceptedPayments = new String[]{"Cash", "GCash"};

        if (this.name.equalsIgnoreCase("NoodleHouse")) {
            this.discountRate = 0.1;
            this.discountForPwd = true;
            this.discountForSenior = true;
        } else {
            this.discountForPwd = false;
            this.discountForSenior = false;
            this.discountRate = 0.0;
        }

        this.priorityPolicy = new FirstComeFirstServed();
        this.queue = new Queue();
    }

    public boolean isOpen(LocalTime time, DayOfWeek day) {

        boolean dayOk = false;

        for (DayOfWeek d : openDays) {
            if (d == day) {
                dayOk = true;
                break;
            }
        }

        if (!dayOk) {
            return false;
        }

        return !time.isBefore(openingTime) && !time.isAfter(closingTime);
    }

    public boolean accepts(String payment) {

        for (String p : acceptedPayments) {
            if (p.equalsIgnoreCase(payment)) {
                return true;
            }
        }

        return false;
    }

    public double discountFor(Customer c) {

        if (discountRate <= 0) {
            return 0;
        }

        if (discountForPwd && c.isPwd()) {
            return discountRate;
        }

        if (discountForSenior && c.isSenior()) {
            return discountRate;
        }

        return 0;
    }

    public MenuItem[] getMenu() {
        return menu;
    }

    public String getName() {
        return name;
    }

    public int getFloor() {
        return floor;
    }

    public LocalTime getOpeningTime() {
        return openingTime;
    }

    public LocalTime getClosingTime() {
        return closingTime;
    }

    public double getTrafficWeight() {
        return trafficWeight;
    }

    public double getDeliveryRate() {
        return deliveryRate;
    }

    public DayOfWeek[] getOpenDays() {
        return openDays;
    }

    public boolean isScheduleAssumed() {
        return scheduleAssumed;
    }

    public String getOrderingMethod() {
        return orderingMethod;
    }

    public String[] getAcceptedPayments() {
        return acceptedPayments;
    }

    public PriorityPolicy getPriorityPolicy() {
        return priorityPolicy;
    }

    public Queue getQueue() {
        return queue;
    }

    public void addMenuItem(MenuItem item) {

        if (menu == null) {
            menu = new MenuItem[1];
            menu[0] = item;
            return;
        }

        MenuItem[] newMenu = new MenuItem[menu.length + 1];

        for (int i = 0; i < menu.length; i++) {
            newMenu[i] = menu[i];
        }

        newMenu[menu.length] = item;
        menu = newMenu;
    }

    public boolean removeMenuItem(String itemName) {

        for (int i = 0; i < menu.length; i++) {

            if (menu[i].getName().equalsIgnoreCase(itemName)) {

                MenuItem[] newMenu = new MenuItem[menu.length - 1];

                for (int j = 0, k = 0; j < menu.length; j++) {
                    if (j != i) {
                        newMenu[k] = menu[j];
                        k++;
                    }
                }

                menu = newMenu;
                return true;
            }
        }

        return false;
    }

    public void recordSale(int quantity, double amount) {

        totalOrders++;
        totalCustomers++;
        quantitySold += quantity;
        totalSales += amount;
    }

    public int getQuantitySold() {
        return quantitySold;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public int getTotalCustomers() {
        return totalCustomers;
    }

    public int getTotalOrders() {
        return totalOrders;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void openStore() {
        isOpen = true;
    }

    public void closeStore() {
        isOpen = false;
    }
}
