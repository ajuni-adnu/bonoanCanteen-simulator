import java.util.Random;

public class CustomerGenerator {
    
    private static Thread customerThread;
private static volatile boolean generatingCustomers = false;
    private static Random rand = new Random();

    private static String[] NAMES = {
        "Juan", "Maria", "Jose", "Ana", "Mark",
        "Grace", "Paolo", "Liza", "Carlo", "Joy"
    };

    public static Customer generateCustomer() {
        int type = rand.nextInt(3);
        String name = NAMES[rand.nextInt(NAMES.length)];

        boolean pwd = rand.nextInt(10) == 0;
        boolean senior = (type != 0) && rand.nextInt(8) == 0;

        boolean hasPwdId = pwd && rand.nextBoolean();
        boolean hasSeniorId = senior && rand.nextBoolean();

        int partySize = 1 + rand.nextInt(4);
        int floor = 1 + rand.nextInt(2);

        double cash = rand.nextInt(301);
        double gcash = rand.nextInt(301);
        double maya = rand.nextInt(301);

        if (type == 0) {
            return new Student(name, pwd, senior, hasPwdId, hasSeniorId, partySize, floor, cash, gcash, maya);
        } else if (type == 1) {
            return new Faculty(name, pwd, senior, hasPwdId, hasSeniorId, partySize, floor, cash, gcash, maya);
        } else {
            return new OtherCustomer(name, pwd, senior, hasPwdId, hasSeniorId, partySize, floor, cash, gcash, maya);
        }
    }

    public static Order generateOrder(Customer customer, Store store) {
        MenuItem[] menu = store.getMenu();
        if (menu == null || menu.length == 0) return null;

        int count = 1 + rand.nextInt(Math.min(3, menu.length));
        MenuItem[] items = new MenuItem[count];
        int[] quantities = new int[count];
        int n = 0;
        double subtotal = 0;

        for (int i = 0; i < count; i++) {
            MenuItem item = menu[rand.nextInt(menu.length)];
            int qty = 1 + rand.nextInt(3);
        if (qty <= item.getStock()) {

    if (item.sell(qty)) {

        items[n] = item;
        quantities[n] = qty;
        subtotal += item.getPrice() * qty;
        n++;

    }
}
        }

        if (n == 0) return null;

        Order order = new Order(customer, store, items, quantities, n, subtotal);
        double rate = store.discountFor(customer);
        if (rate > 0) order.applyDiscount(subtotal * rate);
        return order;
    }
    
}