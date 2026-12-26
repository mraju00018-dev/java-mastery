package daily.week1.Day3Interface;

interface Payment {
    void makePayment();
}
class UPI implements Payment {

    public void makePayment() {
        System.out.println("Payment through UPI");
    }
}

class CreditCard implements Payment {

    public void makePayment() {
        System.out.println("Payment through Credit Card");
    }
}
public class Main {

    public static void main(String[] args) {

        Payment p1 = new UPI();
        Payment p2 = new CreditCard();

        p1.makePayment();
        p2.makePayment();
    }
}