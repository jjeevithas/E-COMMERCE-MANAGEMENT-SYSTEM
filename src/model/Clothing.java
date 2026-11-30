
package model;

public class Clothing extends Product {
    private String size;

    public Clothing(int id, String name, double price,
                    int quantity, String size) {
        super(id, name, price, quantity);
        this.size = size;
    }

    @Override
    public void displayProduct() {
        super.displayProduct();
        System.out.println("Size: " + size);
    }
}
