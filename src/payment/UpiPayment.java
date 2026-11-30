
package payment;

public class UpiPayment extends Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Payment Method: UPI");
        System.out.println("Amount Paid: Rs. " + amount);
        System.out.println("UPI Payment Successful!");
    }
}
