
package model;

import java.io.Serializable;

public class Order implements Serializable {

    private static final long serialVersionUID = 1L;

    private int orderId;
    private Customer customer;
    private double totalAmount;
    private String status;

    public Order(int orderId, Customer customer, double totalAmount) {
        this.orderId = orderId;
        this.customer = customer;
        this.totalAmount = totalAmount;
        this.status = "Placed";
    }

    public void displayOrder() {
        System.out.println("\n----- ORDER DETAILS -----");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Total: Rs. " + totalAmount);
        System.out.println("Status: " + status);
    }
}
