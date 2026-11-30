
package storage;

import java.io.Serializable;
import java.util.ArrayList;

import model.Customer;
import model.Product;
import model.Order;

public class StoreData implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Customer> customers;
    private ArrayList<Product> products;
    private ArrayList<Order> orders;

    private int customerCounter;
    private int orderCounter;

    public StoreData() {
        customers = new ArrayList<>();
        products = new ArrayList<>();
        orders = new ArrayList<>();

        customerCounter = 2;
        orderCounter = 1;
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public ArrayList<Order> getOrders() {
        return orders;
    }

    public int getCustomerCounter() {
        return customerCounter;
    }

    public void setCustomerCounter(int customerCounter) {
        this.customerCounter = customerCounter;
    }

    public int getOrderCounter() {
        return orderCounter;
    }

    public void setOrderCounter(int orderCounter) {
        this.orderCounter = orderCounter;
    }
}
