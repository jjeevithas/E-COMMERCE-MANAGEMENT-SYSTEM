
package service;

import model.Product;
import java.io.Serializable;
import java.util.ArrayList;

public class ProductService implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Product> products;

    // Default constructor
    public ProductService() {
        products = new ArrayList<>();
    }

    // Constructor to load saved products
    public ProductService(ArrayList<Product> products) {
        this.products = products;
    }

    // Get product list for saving
    public ArrayList<Product> getProducts() {
        return products;
    }

    // Add Product
    public void addProduct(Product product) {

        if (searchProduct(product.getProductId()) != null) {
            System.out.println("Product ID already exists!");
            return;
        }

        products.add(product);
        System.out.println("Product added successfully!");
    }

    // View All Products
    public void viewProducts() {

        System.out.println("\n----- AVAILABLE PRODUCTS -----");

        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        for (Product product : products) {
            product.displayProduct();
            System.out.println("----------------------");
        }
    }

    // Search Product by ID
    public Product searchProduct(int id) {

        for (Product product : products) {

            if (product.getProductId() == id) {
                return product;
            }
        }

        return null;
    }

    // Search Product by Name
    public void searchProductByName(String name) {

        boolean found = false;

        System.out.println("\n----- SEARCH RESULTS -----");

        for (Product product : products) {

            if (product.getProductName()
                    .toLowerCase()
                    .contains(name.toLowerCase())) {

                product.displayProduct();
                System.out.println("----------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Product not found!");
        }
    }

    // Update Product Details
    public void updateProduct(int id, String name,
                              double price, int quantity) {

        Product product = searchProduct(id);

        if (product != null) {

            if (name == null || name.trim().isEmpty()
                    || price <= 0 || quantity < 0) {

                System.out.println("Invalid product details!");
                return;
            }

            product.setProductName(name);
            product.setPrice(price);
            product.setQuantity(quantity);

            System.out.println("Product updated successfully!");

        } else {
            System.out.println("Product not found!");
        }
    }

    // Remove Product
    public void removeProduct(int id) {

        Product product = searchProduct(id);

        if (product != null) {

            products.remove(product);
            System.out.println("Product removed successfully!");

        } else {
            System.out.println("Product not found!");
        }
    }
}
