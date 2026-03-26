package csd214.app;

import csd214.app.services.BookstoreService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Scanner;

@Component
public class BookstoreCLI implements CommandLineRunner {

    private final BookstoreService bookstoreService;

    public BookstoreCLI(BookstoreService bookstoreService) {
        this.bookstoreService = bookstoreService;
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n========================================");
        System.out.println("     Bookstore Application (Spring Boot)");
        System.out.println("========================================");

        int choice = 0;
        while (choice != 5) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Search products by max price");
            System.out.println("2. Sell a product");
            System.out.println("3. Sell a product with discount");
            System.out.println("4. List all products");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter max price: ");
                    double maxPrice = scanner.nextDouble();
                    scanner.nextLine();
                    bookstoreService.searchByMaxPrice(maxPrice);
                    break;

                case 2:
                    System.out.print("Enter product ID to sell: ");
                    Long id = scanner.nextLong();
                    scanner.nextLine();
                    bookstoreService.performSale(id);
                    break;

                case 3:
                    System.out.print("Enter product ID: ");
                    Long id2 = scanner.nextLong();
                    System.out.print("Enter discount percentage: ");
                    double discount = scanner.nextDouble();
                    scanner.nextLine();
                    bookstoreService.sellWithDiscount(id2, discount);
                    break;

                case 4:

                    System.out.println("Feature coming soon!");
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }
}