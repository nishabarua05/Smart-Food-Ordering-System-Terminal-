
abstract class PaymentMethod {

    abstract void pay(int amount);
}

class CashPayment extends PaymentMethod {

    @Override
    void pay(int amount) {

        System.out.println("Payment Method: Cash");
        System.out.println("Paid Amount: Tk. " + amount);
        System.out.println("Payment Successful!");
    }
}

class CardPayment extends PaymentMethod {

    @Override
    void pay(int amount) {

        System.out.println("Payment Method: Card");
        System.out.println("Paid Amount: Tk. " + amount);
        System.out.println("Payment Successful!");
    }
}

class OnlinePayment extends PaymentMethod {

    @Override
    void pay(int amount) {

        System.out.println("Payment Method: Online");
        System.out.println("Paid Amount: Tk. " + amount);
        System.out.println("Payment Successful!");
    }
}

public class Payment {

    public void startPayment(java.util.Scanner input, int amount) {

        System.out.println("\n===== PAYMENT MENU =====");
        System.out.println("1. Cash Payment");
        System.out.println("2. Card Payment");
        System.out.println("3. Online Payment");

        System.out.print("Choose Payment Method: ");

        int choice = input.nextInt();

        PaymentMethod payment;

        switch (choice) {

            case 1:
                payment = new CashPayment();
                break;

            case 2:
                payment = new CardPayment();
                break;

            case 3:
                payment = new OnlinePayment();
                break;

            default:
                System.out.println("Invalid Payment Choice!");
                return;
        }

        payment.pay(amount);
    }
}
