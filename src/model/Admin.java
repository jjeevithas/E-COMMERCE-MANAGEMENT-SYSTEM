
package model;

public class Admin extends User {

    public Admin(int id, String name, String email, String password) {
        super(id, name, email, password);
    }

    public void addProduct() {
        System.out.println("Admin can add products.");
    }

    public void removeProduct() {
        System.out.println("Admin can remove products.");
    }
}
