
package model;

import java.io.Serializable;
import java.util.ArrayList;

public class Cart implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<CartItem> items = new ArrayList<>();

    public void addToCart(Product product, int quantity) {
        if (quantity <= 0 || quantity > product.getQuantity()) {
            System.out.println("Invalid quantity or insufficient stock.");
            return;
        }

        items.add(new CartItem(product, quantity));
        System.out.println(product.getProductName() + " added to cart.");
    }

    public void viewCart() {
        double total = 0;

        System.out.println("\n----- SHOPPING CART -----");

        if (items.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        for (CartItem item : items) {
            System.out.println(
                item.getProduct().getProductName() +
                " x " + item.getQuantity() +
                " = Rs. " + item.getSubtotal()
            );

            total += item.getSubtotal();
        }

        System.out.println("Total: Rs. " + total);
    }

    public double getTotal() {
        double total = 0;

        for (CartItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    public ArrayList<CartItem> getItems() {
        return items;
    }

    public void clearCart() {
        items.clear();
    }
}
