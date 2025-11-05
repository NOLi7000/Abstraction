abstract class Product {
    protected String name;
    protected double basePrice;

    public Product(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }
    public abstract void displayDetails();

    public double computeFinalPrice(double taxRate) {
        return basePrice + (basePrice * taxRate / 100);
    }
}

