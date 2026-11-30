
package model;

import java.io.Serializable;

public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    protected int productId;
    protected String productName;
    protected double price;
    protected int quantity;

    // Constructor
    public Product(int productId, String productName,
                   double price, int quantity) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Getter methods
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setter methods
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Reduce stock
    public boolean reduceStock(int qty) {

        if (qty > 0 && qty <= quantity) {
            quantity -= qty;
            return true;
        }

        return false;
    }

    // Display product details
    public void displayProduct() {

        System.out.println("ID: " + productId);
        System.out.println("Name: " + productName);
        System.out.println("Price: Rs. " + price);
        System.out.println("Stock: " + quantity);
    }
}
