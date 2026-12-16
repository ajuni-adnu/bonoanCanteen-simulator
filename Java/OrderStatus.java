public enum OrderStatus {
    RECEIVED("Received"),
    PAYMENT_CONFIRMED("Payment Confirmed"),
    PREPARING("Preparing"),
    READY_FOR_CLAIMING("Ready for Claiming"),
    CLAIMED("Claimed"),
    COMPLETED("Completed");

    private final String label;
    OrderStatus(String label) { this.label = label; }
    public String getLabel() { return label; }
}