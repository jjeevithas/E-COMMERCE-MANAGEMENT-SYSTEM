
package service;

import model.Customer;
import model.Order;
import model.Cart;
import model.CartItem;

import java.io.Serializable;
import java.util.ArrayList;

public class OrderService implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Order> orders;
    private int orderCounter;

    // Default constructor
    public OrderService() {
        orders = new ArrayList<>();
        orderCounter = 1;
    }

    // Constructor to load saved orders
    public OrderService(ArrayList<Order> orders, int orderCounter) {
        this.orders = orders;
        this.orderCounter = orderCounter;
    }

    public ArrayList<Order> getOrders() {
        return orders;
    }

    public int getOrderCounter() {
        return orderCounter;
    }

    public void placeOrder(Customer customer, Cart cart) {

        if (cart.getTotal() <= 0) {
            System.out.println("Your cart is empty!");
            return;
        }

        // Check stock availability
        for (CartItem item : cart.getItems()) {
            if (item.getQuantity() > item.getProduct().getQuantity()) {
                System.out.println("Insufficient stock for "
                        + item.getProduct().getProductName());
                return;
            }
        }

        // Reduce product stock
        for (CartItem item : cart.getItems()) {
            item.getProduct().reduceStock(item.getQuantity());
        }

        // Create new order
        Order order = new Order(
            orderCounter++,
            customer,
            cart.getTotal()
        );

        orders.add(order);

        System.out.println("Order placed successfully!");
        order.displayOrder();

        // Clear cart after successful order
        cart.clearCart();
    }

    public void viewOrders() {

        System.out.println("\n----- ALL ORDERS -----");

        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        for (Order order : orders) {
            order.displayOrder();
        }
    }
}
