public class MenuItem {
    private String name;
    private double price;
    private int stock;
    private int quantitySold;

    public MenuItem(String name, double price, int stock){
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.quantitySold = 0;
    }
    //2nd constructor
    public MenuItem(String name, double price){
        this(name, price, 50);   // starts with 50 in stock
    }

    public String getName() {
        return name;
    }
    
    public void setName(String name) {
    this.name = name;
}
    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public int getQuantitySold() {
        return quantitySold;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void addStock(int amount) {
        stock += amount;
    }

    // Returns true if the sale worked, false if not enough stock
    public boolean sell(int quantity)
    {
        if (quantity > stock) {
            return false;
        }
        stock -= quantity;
        quantitySold += quantity;
        return true;
    }
    
    
}