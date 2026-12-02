package tp3;

public class Main {

    public static void main(String[] args) {
        // A. Create book1 via the PARAMETERIZED constructor
        // (Task 1: the constructor now takes pages as the last argument)
        Book book1 = new Book("Clean Code", "Robert C. Martin", 3200.0, 2008, 464);

        // B. Create book2 via the DEFAULT constructor + setters
        Book book2 = new Book();
        // book2.setTitle("Effective Java");
        // book2.setAuthor("Joshua Bloch");
        // book2.setPrice(4500.0);
        // book2.setYear(2018);

        // C. Display both
        System.out.println("=== Book 1 ===");
        book1.displayInfo();
        System.out.println("=== Book 2 ===");
        book2.displayInfo();

        // D. Test VALIDATION -- these should be REJECTED
        System.out.println("\n--- Testing validation ---");
        book1.setPrice(-500.0);   // Invalid price
        book1.setYear(1200);      // Invalid year
        book1.setTitle("");       // Invalid title
        book1.setAuthor(null);    // Invalid author

        // E. Valid changes should be accepted
        book1.setPrice(2900.0);   // Accepted
        System.out.println("\n=== Book 1 after valid price update ===");
        book1.displayInfo();

        // F. isRecent() behavior
        System.out.println("Is Book 1 recent ? " + book1.isRecent());
        System.out.println("Is Book 2 recent ? " + book2.isRecent());

        // G. Copy constructor
        Book book3 = new Book(book1);
        book3.setTitle("Clean Code (2nd Edition)");
        System.out.println("\n=== Book 3 (copy of Book 1) ===");
        book3.displayInfo();

        // ===== Task 1: test the validated pages attribute =====
        System.out.println("\n--- Task 1: testing pages ---");
        System.out.println("Book 1 pages: " + book1.getPages());
        book1.setPages(500);      // Accepted
        System.out.println("Book 1 pages after update: " + book1.getPages());

        // ===== Task 2: a fourth book using the parameterized constructor ONLY (no setters) =====
        Book book4 = new Book("The Alchemist", "Paulo Coelho", 1800.0, 1988, 208);
        System.out.println("\n=== Book 4 (my favorite book) ===");
        book4.displayInfo();

        // ===== Task 3: Full
        System.out.println("\n--- Task 3: invalid values on book4 (must be rejected) ---");

        book4.setPages(0);        
        book4.displayInfo();     

        book4.setPages(-10);     
        book4.displayInfo();     

        book4.setYear(2050);     
        book4.displayInfo();     

        System.out.println("\n--- Task 3: valid values on book4 (must be accepted) ---");

        book4.setPages(250);     
        book4.displayInfo();     

        book4.setYear(1995);    
        book4.displayInfo();      

        // ===== Task 4: 
     // Task 4
        System.out.println("Book 1 is long ? " + book1.islong());
        System.out.println("Book 2 is long ? " + book2.islong());
        System.out.println("Book 3 is long ? " + book3.islong());
        System.out.println("Book 4 is long ? " + book4.islong());
        // H. Static counter
        System.out.println("Total books created : " + Book.getBookCount());
    }
}