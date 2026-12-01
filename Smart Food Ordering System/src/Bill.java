
public class Bill {

    public int calculateBill(int price, int quantity) {
        return price * quantity;
    }

    public int calculateBill(int price, int quantity, int discount) {
        return (price * quantity) - discount;
    }

}

