
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Order {

    public int placeOrder(Scanner input) {

        System.out.println("\n===== FOOD ORDER =====");
        System.out.println("1. Burger - Tk. 150");
        System.out.println("2. Pizza - Tk. 300");
        System.out.println("3. Sandwich - Tk. 100");

        System.out.print("Choose your food (1-3): ");
        int choice = input.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();

        int price = 0;
        String foodName = "";

        switch (choice) {

            case 1:
                foodName = "Burger";
                price = 150;
                break;

            case 2:
                foodName = "Pizza";
                price = 300;
                break;

            case 3:
                foodName = "Sandwich";
                price = 100;
                break;

            default:
                System.out.println("Invalid food choice!");
                return 0;
        }

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return 0;
        }

        Bill bill = new Bill();

        int total = bill.calculateBill(price, quantity);

        System.out.println("\n===== ORDER SUMMARY =====");
        System.out.println("Food: " + foodName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: Tk. " + total);
        System.out.println("Discount: Tk. 0");

        try {

            FileWriter writer =
                new FileWriter("orders.txt", true);

            writer.write("Food: " + foodName + "\n");
            writer.write("Quantity: " + quantity + "\n");
            writer.write("Total Bill: Tk. " + total + "\n");
            writer.write("----------------------\n");

            writer.close();

            System.out.println("Order saved successfully!");

        } catch (IOException e) {

            System.out.println("Could not save order.");
        }

        return total;
    }
}
