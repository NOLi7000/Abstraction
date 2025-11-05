class Electronic extends Product {
     int warrantyPeriod; 

    
    public Electronic(String name, double basePrice, int warrantyPeriod) {
        super(name, basePrice);
        this.warrantyPeriod = warrantyPeriod;
    }

    @Override
    public void displayDetails() {
        System.out.println("Electronic Item: " + name);
        System.out.println("Warranty Period: " + warrantyPeriod + " months");
        System.out.println("Base Price: $" + basePrice);
    }
}
