public class Main {
    public static void main(String[] args) {
        
        Book book1 = new Book("Java Programmings", 45.0, "John Doe");
        Electronic laptop = new Electronic("Laptops", 850.0, 24);

        System.out.println("=== BOOK DETAILS ===");
        book1.displayDetails();
        System.out.println("Final Prices (with 15% taxes): $" + book1.computeFinalPrice(10));
        System.out.println();

        System.out.println("=== ELECTRONICS ITEM DETAILS ===");
        laptop.displayDetails();
        System.out.println("Final Prices (with 15% taxes): $" + laptop.computeFinalPrice(15));
    }
}
