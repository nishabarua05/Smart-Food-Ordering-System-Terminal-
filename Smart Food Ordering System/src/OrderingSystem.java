
import java.util.Scanner;

public class OrderingSystem {

    public int startOrdering(Scanner input) {

        int choice;
        int total = 0;

        do {
            System.out.println("\n===== FOOD ORDERING SYSTEM =====");
            System.out.println("1. Place Food Order");
            System.out.println("2. Back to Main Menu");

            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    Order order = new Order();
                    total = order.placeOrder(input);

                    if (total > 0) {
                        return total;
                    }

                    break;

                case 2:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 2);

        return 0;
    }
}
