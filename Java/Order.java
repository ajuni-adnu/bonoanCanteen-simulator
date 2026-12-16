public class Order {
    private Customer customer;
    private Store store;
    private MenuItem[] items;
    private int[] quantities;
    private int itemCount;
    private double subtotal;
    private double discount;
    private double total;
    private OrderStatus status;
    private String paymentMethod;

    public Order(Customer customer, Store store, MenuItem[] items,
                 int[] quantities, int itemCount, double subtotal) {
        this.customer = customer;
        this.store = store;
        this.items = items;
        this.quantities = quantities;
        this.itemCount = itemCount;
        this.subtotal = subtotal;
        this.discount = 0;
        this.total = subtotal;
        this.status = OrderStatus.RECEIVED;
        this.paymentMethod = null;
    }

    public Customer getCustomer() { return customer; }
    public Store getStore() { return store; }
    public MenuItem[] getItems() { return items; }
    public int[] getQuantities() { return quantities; }
    public int getItemCount() { return itemCount; }
    public double getSubtotal() { return subtotal; }
    public double getDiscount() { return discount; }
    public double getTotal() { return total; }
    public OrderStatus getStatus() { return status; }
    public String getPaymentMethod() { return paymentMethod; }

    public void applyDiscount(double amount) {
        this.discount = amount;
        this.total = subtotal - amount;
    }

    public void setPaymentMethod(String method) {
        this.paymentMethod = method;
        this.status = OrderStatus.PAYMENT_CONFIRMED;
    }

    public void setStatus(OrderStatus s) { this.status = s; }
}