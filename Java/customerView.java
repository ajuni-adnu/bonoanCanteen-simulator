
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class customerView {

    private static Random rand = new Random();
    private static boolean queuesGenerated = false;

    private static SimulationClock clock;
    private static ArrayList<Order> transactionHistory = new ArrayList<>();

    private static Table[] tables = {
        new Table("Table 1", 1, 4, 3),
        new Table("Table 2", 1, 6, 6),
        new Table("Table 3", 2, 2, 0),
        new Table("Table 4", 2, 4, 2)
    };

    public static void display(Scanner input, Customer customer, Store[] stores, SimulationClock simClock) {

        clock = simClock;

        if (!queuesGenerated) {
            generateRandomQueues(stores, clock);
            queuesGenerated = true;
        }

        LocalDateTime today = clock.now();

        boolean isVacation =
                (today.getMonthValue() == 12 && today.getDayOfMonth() >= 17)
                || (today.getMonthValue() == 1 && today.getDayOfMonth() <= 10)
                || (today.getMonthValue() == 5 && today.getDayOfMonth() >= 27)
                || (today.getMonthValue() == 6 && today.getDayOfMonth() <= 7)
                || (today.getMonthValue() == 7
                    && today.getDayOfMonth() >= 16
                    && today.getDayOfMonth() <= 26);

        boolean isSunday = today.getDayOfWeek() == DayOfWeek.SUNDAY;

        int choice;

        do {
            printHeader("CUSTOMER DASHBOARD");

            System.out.println("Customer: " + customer.getName()
                    + " (" + customer.getClassification() + ")");
            System.out.println("Floor: " + customer.getCurrentFloor());

            System.out.println("\n[1] Explore the Canteen");
            System.out.println("[2] View Customer Details");
            System.out.println("[3] Tutorial");
            System.out.println("[4] Back to Main Menu");

            System.out.print("\nEnter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    if (isVacation || isSunday) {
                        System.out.println("School is Closed");
                        pause(input);
                        break;
                    }
                    exploreCanteen(input, customer, stores, clock);
                    break;

                case 2:
                    viewCustomerDetails(input, customer);
                    break;

                case 3:
                    showTutorial(input);
                    break;

                case 4:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);
    }

    private static void printHeader(String title) {
        clearscreen();

        System.out.println("\n================================================");
        System.out.println("  " + title);
        System.out.println("  " + clock.display());
        System.out.println("================================================");
    }

    public static void exploreCanteen(
            Scanner input,
            Customer customer,
            Store[] stores,
            SimulationClock Clock) {

        int choice;

        do {
            printHeader("EXPLORE CANTEEN");

            System.out.println("You are on floor " + customer.getCurrentFloor());

            System.out.println("\n[1] Move to 1st Floor");
            System.out.println("[2] Move to 2nd Floor");
            System.out.println("[3] View stores on current floor");
            System.out.println("[4] Back");

            System.out.print("\nSelect: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    moveFloor(customer, 1);
                    break;

                case 2:
                    moveFloor(customer, 2);
                    break;

                case 3:
                    viewFloorStores(input, customer, stores, customer.getCurrentFloor(), clock);
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);
    }

    private static void moveFloor(Customer customer, int floor) {
        customer.setCurrentFloor(floor);

        System.out.println(customer.getName()
                + " moved to floor " + floor + ".");
    }

    public static void viewFloorStores(
            Scanner input,
            Customer customer,
            Store[] stores,
            int floor, 
            SimulationClock simClock) {

        printHeader("FLOOR " + floor + " STORES");

        boolean found = false;

        LocalDateTime now = clock.now();

        int index = 0;
        Store[] floorStores = new Store[stores.length];

        for (Store s : stores) {
            if (s.getFloor() == floor) {

                floorStores[index++] = s;

                boolean open = s.isOpen(
                        now.toLocalTime(),
                        now.getDayOfWeek()
                );

                String tag = open ? "OPEN" : "CLOSED";

                if (s.isScheduleAssumed()) {
                    tag += " (assumed)";
                }

                System.out.println("[" + index + "] "
                        + s.getName() + " — " + tag);

                System.out.println("    Hours: "
                        + s.getOpeningTime() + " – " + s.getClosingTime());

                System.out.println("    Queue: " + s.getQueue().length()
                        + " (regular " + s.getQueue().regularLength()
                        + ", priority " + s.getQueue().priorityLength() + ")");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No stores on this floor.");
            return;
        }

        System.out.println("[0] Back");

        System.out.print("\nSelect store to enter: ");
        int pick = input.nextInt();
        input.nextLine();

        if (pick >= 1 && pick <= index) {
            enterStore(input, customer, floorStores[pick - 1], stores, clock);
        }
    }

    private static void enterStore(
            Scanner input,
            Customer customer,
            Store store,
            Store[] stores, SimulationClock Clock) {

        LocalDateTime now = clock.now();

        boolean open = store.isOpen(
                now.toLocalTime(),
                now.getDayOfWeek()
        );

        printHeader(store.getName());

        System.out.println("Status: " + (open ? "OPEN" : "CLOSED"));
        System.out.println("Ordering: " + store.getOrderingMethod());
        System.out.println("Payments: " + join(store.getAcceptedPayments()));

        if (!open) {
            System.out.println("\nThis store is closed. You may pick another store.");
            pause(input);
            return;
        }

        viewMenu(store);

        System.out.print("\n[1] Place an order   [2] Back\nSelect: ");
        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {
            placeOrder(input, customer, store, stores, Clock);
        }
    }

    private static void placeOrder(
            Scanner input,
            Customer customer,
            Store store,
            Store[] stores,SimulationClock Clock) {

        MenuItem[] menu = store.getMenu();

        if (menu == null || menu.length == 0) {
            System.out.println("No menu items available.");
            pause(input);
            return;
        }

        int[] chosenQty = new int[menu.length];
        double subtotal = 0;

        while (true) {

            printHeader("ORDER — " + store.getName());

            System.out.println("\n--- MENU ---");

            for (int i = 0; i < menu.length; i++) {
                System.out.println("[" + (i + 1) + "] "
                        + menu[i].getName()
                        + " - PHP " + format(menu[i].getPrice())
                        + " (stock: " + menu[i].getStock() + ")");
            }

            System.out.println("[0] Done selecting");
            System.out.print("Pick item: ");

            int pick = input.nextInt();
            input.nextLine();

            if (pick == 0) {
                break;
            }

            if (pick < 1 || pick > menu.length) {
                System.out.println("Invalid.");
                continue;
            }

            System.out.print("Quantity: ");
            int qty = input.nextInt();
            input.nextLine();

            if (qty <= 0) {
                System.out.println("Invalid quantity.");
                continue;
            }

            if (qty > menu[pick - 1].getStock()) {
                System.out.println("Not enough stock.");
                continue;
            }

            if (chosenQty[pick - 1] + qty > menu[pick - 1].getStock()) {
                System.out.println("Exceeds remaining stock.");
                continue;
            }

            chosenQty[pick - 1] += qty;
            subtotal += menu[pick - 1].getPrice() * qty;
        }

        int itemCount = 0;

        for (int qty : chosenQty) {
            if (qty > 0) {
                itemCount++;
            }
        }

        if (itemCount == 0) {
            System.out.println("No items selected. Order cancelled.");
            pause(input);
            return;
        }

        MenuItem[] items = new MenuItem[itemCount];
        int[] quantities = new int[itemCount];

        int n = 0;

        for (int i = 0; i < chosenQty.length; i++) {
            if (chosenQty[i] > 0) {
                items[n] = menu[i];
                quantities[n] = chosenQty[i];
                n++;
            }
        }

        Order order = new Order(
                customer,
                store,
                items,
                quantities,
                itemCount,
                subtotal
        );

        double rate = store.discountFor(customer);

        if (rate > 0) {
            order.applyDiscount(subtotal * rate);

            System.out.println("\nDiscount applied: "
                    + (int) (rate * 100) + "% (-PHP "
                    + format(subtotal * rate) + ")");
        }

        printHeader("ORDER SUMMARY");

        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getName()
                    + " x" + quantities[i]
                    + " = PHP " + format(items[i].getPrice() * quantities[i]));
        }

        System.out.println("Subtotal: PHP " + format(order.getSubtotal()));
        System.out.println("Discount: PHP " + format(order.getDiscount()));
        System.out.println("Total:    PHP " + format(order.getTotal()));

        System.out.print("\nConfirm order? [1] Yes  [2] No\nSelect: ");
        int confirm = input.nextInt();
        input.nextLine();

        if (confirm != 1) {
            System.out.println("Order cancelled.");
            pause(input);
            return;
        }

        boolean priorityLane = store.getPriorityPolicy().isEligible(
                customer,
                hasId(customer, store)
        );

        store.getQueue().enqueue(customer, priorityLane);

        String lane = priorityLane ? "PRIORITY" : "REGULAR";

        while (!store.getQueue().isNext(customer)) {

            printHeader("QUEUE STATUS");

            int pos = store.getQueue().positionOf(customer);

            System.out.println("\nYou are in the " + lane
                    + " queue at position " + pos + ".");

            Customer served = store.getQueue().processNextCustomer();

            if (served != null) {
                System.out.println(served.getName() + " has been served.");
            }

            clock.advance(1);

            for (int i = 5; i >= 0; i--) {
                System.out.print("\rWaiting time: " + i + "s");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }

        if (!processPayment(input, customer, store, order)) {
            store.getQueue().dequeue(priorityLane);
            pause(input);
            return;
        }

        order.setStatus(OrderStatus.PREPARING);

        System.out.println("\nOrder status: " + order.getStatus().getLabel());

        for (int i = 30; i >= 0; i--) {
            System.out.print("\rWaiting time: " + i + "s");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println();

        clock.advance(5);

        order.setStatus(OrderStatus.READY_FOR_CLAIMING);

        System.out.println("Order status: " + order.getStatus().getLabel());

        store.getQueue().dequeue(priorityLane);

        for (int i = 0; i < itemCount; i++) {
            items[i].sell(quantities[i]);
        }

        store.totalOrders++;
        store.totalSales += order.getTotal();
        store.totalCustomers++;

        order.setStatus(OrderStatus.CLAIMED);

        System.out.println("Order status: " + order.getStatus().getLabel());
        System.out.println("You claimed your order at " + store.getName() + ".");

        customer.setCurrentOrder(order);
        transactionHistory.add(order);

        System.out.print("\nTake a table while you eat? [1] Yes  [2] No\nSelect: ");
        int sit = input.nextInt();
        input.nextLine();

        if (sit == 1) {
            seatCustomer(input, customer);
        }

        order.setStatus(OrderStatus.COMPLETED);

        System.out.println("Order status: " + order.getStatus().getLabel());

        pause(input);

        for (Store s : stores) {
            s.getQueue().clearQueue();
        }
        
        generateRandomQueues(stores,clock);
    }

    private static boolean hasId(Customer customer, Store store) {

        if (customer.isPwd() && customer.hasPwdId()) {
            return true;
        }

        if (customer.isSenior() && customer.hasSeniorId()) {
            return true;
        }

        return false;
    }

    private static boolean processPayment(
            Scanner input,
            Customer customer,
            Store store,
            Order order) {

        printHeader("PAYMENT");

        System.out.println("Total due: PHP " + format(order.getTotal()));

        String[] accepted = store.getAcceptedPayments();

        System.out.println("Accepted methods:");

        for (int i = 0; i < accepted.length; i++) {
            System.out.println("[" + (i + 1) + "] " + accepted[i]);
        }

        System.out.print("Choose payment method: ");
        int pick = input.nextInt();
        input.nextLine();

        if (pick < 1 || pick > accepted.length) {
            System.out.println("Invalid payment method.");
            return false;
        }

        String method = accepted[pick - 1];

        double balance = 0;

        if (method.equalsIgnoreCase("Cash")) {
            balance = customer.getCashBalance();
        } else if (method.equalsIgnoreCase("GCash")) {
            balance = customer.getGcashBalance();
        } else if (method.equalsIgnoreCase("Maya")) {
            balance = customer.getMayaBalance();
        } else {
            balance = customer.getGcashBalance()
                    + customer.getMayaBalance();
        }

        if (balance < order.getTotal()) {
            System.out.println("Insufficient funds. Payment cancelled.");
            return false;
        }

        if (method.equalsIgnoreCase("Cash")) {

            customer.setCashBalance(
                    customer.getCashBalance() - order.getTotal()
            );

            double change = Math.max(0, balance - order.getTotal());

            if (change > 0) {
                System.out.println("Change: PHP " + format(change));
            }

        } else if (method.equalsIgnoreCase("GCash")) {

            customer.setGcashBalance(
                    customer.getGcashBalance() - order.getTotal()
            );

        } else if (method.equalsIgnoreCase("Maya")) {

            customer.setMayaBalance(
                    customer.getMayaBalance() - order.getTotal()
            );

        } else {

            double remaining = order.getTotal();

            double fromG = Math.min(
                    customer.getGcashBalance(),
                    remaining
            );

            customer.setGcashBalance(
                    customer.getGcashBalance() - fromG
            );

            remaining -= fromG;

            if (remaining > 0) {
                customer.setMayaBalance(
                        customer.getMayaBalance() - remaining
                );
            }
        }

        order.setPaymentMethod(method);

        System.out.println("Payment successful via " + method + ".");

        return true;
    }

    private static void seatCustomer(Scanner input, Customer customer) {

        printHeader("TABLES");

        for (Table t : tables) {
            System.out.println(t.getId()
                    + " (Floor " + t.getFloor() + ") — "
                    + t.getStatus() + " "
                    + t.getOccupied() + "/" + t.getCapacity());
        }

        System.out.print("Choose table number: ");
        int pick = input.nextInt();
        input.nextLine();

        if (pick < 1 || pick > tables.length) {
            System.out.println("Invalid table.");
            return;
        }

        Table t = tables[pick - 1];

        if (t.seat(customer.getPartySize())) {
            customer.setSeated(true);
            System.out.println("Seated at " + t.getId() + ".");
        } else {
            System.out.println("Not enough seats at " + t.getId() + ".");
        }
    }

    public static void viewCustomerDetails(
            Scanner input,
            Customer customer) {

        int choice;

        do {
            printHeader("CUSTOMER DETAILS");

            System.out.println("Name: " + customer.getName());
            System.out.println("Classification: " + customer.getClassification());

            System.out.println("PWD: " + (customer.isPwd() ? "Yes" : "No")
                    + " (ID: " + (customer.hasPwdId() ? "Yes" : "No") + ")");

            System.out.println("Senior Citizen: "
                    + (customer.isSenior() ? "Yes" : "No")
                    + " (ID: " + (customer.hasSeniorId() ? "Yes" : "No") + ")");

            System.out.println("Party Size: " + customer.getPartySize());
            System.out.println("Current Floor: " + customer.getCurrentFloor());

            System.out.println("\nCash Balance: PHP "
                    + format(customer.getCashBalance()));

            System.out.println("GCash Balance: PHP "
                    + format(customer.getGcashBalance()));

            System.out.println("Maya Balance: PHP "
                    + format(customer.getMayaBalance()));

            System.out.println("\n[1] Back");
            System.out.print("Enter choice: ");

            choice = input.nextInt();
            input.nextLine();

        } while (choice != 1);
    }

    public static void viewTransactionHistory(Customer customer) {

        printHeader("TRANSACTION HISTORY");

        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (Order o : transactionHistory) {
            System.out.println(o.getStore().getName()
                    + " — PHP " + format(o.getTotal())
                    + " — " + o.getPaymentMethod()
                    + " — " + o.getStatus().getLabel());
        }

        pause(new Scanner(System.in));
    }

    private static void viewMenu(Store store) {

        System.out.println("\n---------- MENU ----------");

        MenuItem[] menu = store.getMenu();

        if (menu == null || menu.length == 0) {
            System.out.println("No menu items available.");
            return;
        }

        for (int i = 0; i < menu.length; i++) {
            System.out.println("[" + (i + 1) + "] "
                    + menu[i].getName()
                    + " - PHP " + format(menu[i].getPrice()));
        }
    }

    private static String join(String[] arr) {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }

            sb.append(arr[i]);
        }

        return sb.toString();
    }

    private static String format(double value) {
        return String.format("%.2f", value);
    }

    private static void pause(Scanner input) {
        System.out.print("\nPress Enter to continue...");
        input.nextLine();
    }

    public static void clearscreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

   private static void generateRandomQueues(Store[] stores,SimulationClock Clock) {
        LocalDateTime rightnow = clock.now();
        for (Store store : stores) {
            if (store.isOpen(rightnow.toLocalTime(), rightnow.getDayOfWeek())) {
               int regularCount = rand.nextInt(8);
               int priorityCount = rand.nextInt(5);

               for (int i = 0; i < regularCount; i++) {
                   Customer customer = CustomerGenerator.generateCustomer();
                   store.getQueue().enqueue(customer, false);
               }

               for (int i = 0; i < priorityCount; i++) {

                   Customer customer = CustomerGenerator.generateCustomer();

                   boolean eligible = store.getPriorityPolicy().isEligible(
                           customer,
                           hasId(customer, store)
                   );

                   if (eligible) {
                       store.getQueue().enqueue(customer, true);
                   } else {
                       store.getQueue().enqueue(customer, false);
                   }
               }
            }
        }
    }

    private static void showTutorial(Scanner input) {

        printHeader("CUSTOMER GUIDE");

        System.out.println("\nWELCOME TO THE SCHOOL CANTEEN!");
        System.out.println("Follow these simple steps to order your food.\n");
        pause(input);

        System.out.println("1. EXPLORE THE CANTEEN");
        System.out.println("   - Select Explore the Canteen.");
        System.out.println("   - Choose which floor you want to visit.");
        System.out.println("   - View the available stores on that floor.\n");
        pause(input);

        System.out.println("2. CHOOSE A STORE");
        System.out.println("   - Select a store you want to enter.");
        System.out.println("   - Check if the store is OPEN.");
        System.out.println("   - Review its menu and accepted payment methods.\n");
        pause(input);

        System.out.println("3. PLACE YOUR ORDER");
        System.out.println("   - Select Place an Order.");
        System.out.println("   - Choose your desired food items.");
        System.out.println("   - Enter the quantity for each item.");
        System.out.println("   - Select Done when finished.\n");
        pause(input);

        System.out.println("4. REVIEW YOUR ORDER");
        System.out.println("   - Check your selected items and quantities.");
        System.out.println("   - Review the subtotal, discounts, and total.");
        System.out.println("   - Confirm your order to proceed.\n");
        pause(input);

        System.out.println("5. JOIN THE QUEUE");
        System.out.println("   - You will automatically join the appropriate queue.");
        System.out.println("   - Eligible customers may use the priority lane.");
        System.out.println("   - Wait until it is your turn.\n");
        pause(input);

        System.out.println("6. PAY FOR YOUR ORDER");
        System.out.println("   - Select an accepted payment method.");
        System.out.println("   - Payment will be deducted from your balance.");
        System.out.println("   - Make sure you have sufficient funds.\n");
        pause(input);

        System.out.println("7. WAIT AND CLAIM YOUR ORDER");
        System.out.println("   - Your order will be prepared by the store.");
        System.out.println("   - Wait until the status becomes READY FOR CLAIMING.");
        System.out.println("   - Claim your order when it is ready.\n");
        pause(input);

        System.out.println("8. FIND A TABLE");
        System.out.println("   - Choose whether you want to occupy a table.");
        System.out.println("   - Select an available table.");
        System.out.println("   - Make sure there are enough seats for your party.\n");
        pause(input);

        System.out.println("9. CHECK YOUR TRANSACTIONS");
        System.out.println("   - Return to the Customer Dashboard.");
        System.out.println("   - Select History of Transactions.");
        System.out.println("   - Review your previous orders and payments.\n");
        pause(input);

        System.out.println("==============================================");
        System.out.println("       ENJOY YOUR MEAL! THANK YOU!");
        System.out.println("==============================================");

        pause(input);
    }
}
