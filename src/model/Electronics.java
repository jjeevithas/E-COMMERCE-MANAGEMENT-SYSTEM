
package model;

public class Electronics extends Product {
    private int warranty;

    public Electronics(int id, String name, double price,
                       int quantity, int warranty) {
        super(id, name, price, quantity);
        this.warranty = warranty;
    }

    @Override
    public void displayProduct() {
        super.displayProduct();
        System.out.println("Warranty: " + warranty + " years");
    }
}
