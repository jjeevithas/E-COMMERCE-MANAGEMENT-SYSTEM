
package model;

public class Grocery extends Product {
    private String expiryDate;

    public Grocery(int id, String name, double price,
                   int quantity, String expiryDate) {
        super(id, name, price, quantity);
        this.expiryDate = expiryDate;
    }

    @Override
    public void displayProduct() {
        super.displayProduct();
        System.out.println("Expiry Date: " + expiryDate);
    }
}
