
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Login {

    private Scanner input;

    public Login(Scanner input) {
        this.input = input;
    }

    public void loginUser() {

        System.out.println("\n===== USER LOGIN =====");
        System.out.println("1. Login");
        System.out.println("2. Forgot Password");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter choice: ");

        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {

            System.out.print("Enter username: ");
            String username = input.nextLine();

            System.out.print("Enter password: ");
            String password = input.nextLine();

            boolean found = false;

            try {
                Scanner file = new Scanner(new File("users.txt"));

                while (file.hasNextLine()) {

                    String line = file.nextLine();
                    String[] data = line.split(":");

                    if (data[0].equals(username)
                            && data[1].equals(password)) {
                        found = true;
                        break;
                    }
                }

                file.close();

                if (found) {
                    System.out.println("Login Successful!");
                } else {
                    System.out.println("Wrong Username or Password!");
                }

            } catch (Exception e) {
                System.out.println("Please Register First!");
            }

        } else if (choice == 2) {

            forgotPassword();

        } else if (choice == 3) {

            return;

        } else {

            System.out.println("Invalid Choice!");
        }
    }

    public void forgotPassword() {

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter new password: ");
        String newPassword = input.nextLine();

        boolean found = false;

        try {
            File file = new File("users.txt");
            Scanner reader = new Scanner(file);

            String allData = "";

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] data = line.split(":");

                if (data[0].equals(username)) {
                    line = username + ":" + newPassword;
                    found = true;
                }

                allData = allData + line + "\n";
            }

            reader.close();

            if (found) {
                FileWriter writer = new FileWriter(file);
                writer.write(allData);
                writer.close();

                System.out.println("Password Changed Successfully!");

            } else {
                System.out.println("Username Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error Occurred!");
        }
    }
}
