
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Welcome welcome = new Welcome();
        Registration registration = new Registration(input);
        Login login = new Login(input);
        OrderingSystem orderingSystem = new OrderingSystem();
        Payment payment = new Payment();

        welcome.showWelcome();

        int choice;

        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. User Registration");
            System.out.println("2. User Login");
            System.out.println("3. Food Ordering");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    registration.registerUser();
                    break;

                case 2:
                    login.loginUser();
                    break;

                case 3:

                    int total = orderingSystem.startOrdering(input);

                    if (total > 0) {

                        System.out.println("\n===== PAYMENT =====");

                        payment.startPayment(input, total);
                    }

                    break;

                case 4:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        input.close();
    }
}
