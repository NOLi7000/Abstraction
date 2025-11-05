class Book extends Product {
 String author;

    public Book(String name, double basePrice, String author) {
        super(name, basePrice);
        this.author = author;
    }

    @Override
    public void displayDetails() {
        System.out.println("Book Name: " + name);
        System.out.println("Author: " + author);
        System.out.println("Base Price: $" + basePrice);
    }
}
