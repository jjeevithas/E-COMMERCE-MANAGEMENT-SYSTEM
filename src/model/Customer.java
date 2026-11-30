
package model;

public class Customer extends User {

    private Cart cart;

    public Customer(int id, String name, String email, String password) {
        super(id, name, email, password);
        this.cart = new Cart();
    }

    public void shop() {
        System.out.println(name + " is shopping.");
    }

    public Cart getCart() {
        return cart;
    }

    public void viewAccountDetails() {
        System.out.println("\n--- CUSTOMER ACCOUNT DETAILS ---");
        displayDetails();
    }
}
