
package payment;

public class CardPayment extends Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Payment Method: Debit/Credit Card");
        System.out.println("Amount Paid: Rs. " + amount);
        System.out.println("Card Payment Successful!");
    }
}
