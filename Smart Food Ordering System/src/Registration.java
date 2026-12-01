
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Registration {

    private Scanner input;

    public Registration(Scanner input) {
        this.input = input;
    }

    public void registerUser() {

        System.out.println("\n===== USER REGISTRATION =====");
        System.out.println("1. Create Account");
        System.out.println("2. Back to Main Menu");
        System.out.print("Enter choice: ");

        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {

            System.out.print("Enter username: ");
            String username = input.nextLine();

            System.out.print("Enter password: ");
            String password = input.nextLine();

            try {
                FileWriter writer = new FileWriter("users.txt", true);

                writer.write(username + ":" + password + "\n");
                writer.close();

                System.out.println("Registration Successful!");

            } catch (IOException e) {
                System.out.println("Registration Failed!");
            }

        } else if (choice == 2) {

            return;

        } else {

            System.out.println("Invalid Choice!");
        }
    }
}
