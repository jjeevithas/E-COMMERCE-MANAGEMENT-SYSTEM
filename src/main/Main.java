
package main;

import model.*;
import service.*;
import payment.*;
import storage.*;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    // Safely read integer input
    public static int readInt(Scanner sc) {
        while (true) {
            String input = sc.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print(
                    "Invalid input! Please enter a number: "
                );
            }
        }
    }

    // Safely read decimal input
    public static double readDouble(Scanner sc) {
        while (true) {
            String input = sc.nextLine().trim();

            try {
                double value = Double.parseDouble(input);

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.print("Enter a valid price: ");

            } catch (NumberFormatException e) {
                System.out.print("Invalid price! Enter again: ");
            }
        }
    }

    // Save all project data
    public static void saveAll(
            StoreData data,
            ProductService productService,
            OrderService orderService) {

        data.setOrderCounter(orderService.getOrderCounter());

        DataStorage.saveData(data, "ecommerce_data.dat");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Load previously saved data
        StoreData storeData =
            (StoreData) DataStorage.loadData("ecommerce_data.dat");

        // Create initial data if no saved file exists
        if (storeData == null) {

            storeData = new StoreData();

            storeData.getCustomers().add(
                new Customer(
                    1, "Jeevitha",
                    "customer@gmail.com", "1234"
                )
            );

            storeData.getProducts().add(
                new Electronics(1, "Laptop", 55000, 10, 2)
            );

            storeData.getProducts().add(
                new Clothing(2, "T-Shirt", 599, 20, "M")
            );

            storeData.getProducts().add(
                new Grocery(3, "Rice", 800, 15, "30-12-2026")
            );
        }

        ArrayList<Customer> customers =
            storeData.getCustomers();

        ProductService productService =
            new ProductService(storeData.getProducts());

        OrderService orderService =
            new OrderService(
                storeData.getOrders(),
                storeData.getOrderCounter()
            );

        Admin admin = new Admin(
            101, "Admin", "admin@gmail.com", "0512"
        );

        int customerCounter = storeData.getCustomerCounter();

        int choice;

        // MAIN MENU
        do {

            System.out.println("\n===== JAVA E-COMMERCE SYSTEM =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Customer Registration");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = readInt(sc);

            switch (choice) {

                // ADMIN LOGIN
                case 1:

                    System.out.print("Enter Admin Email: ");
                    String adminEmail = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String adminPassword = sc.nextLine();

                    if (admin.login(adminEmail, adminPassword)) {

                        int adminChoice;

                        do {

                            System.out.println("\n--- ADMIN MENU ---");
                            System.out.println("1. Add Product");
                            System.out.println("2. View Products");
                            System.out.println("3. Remove Product");
                            System.out.println("4. View Orders");
                            System.out.println("5. Logout");
                            System.out.print("Enter choice: ");

                            adminChoice = readInt(sc);

                            switch (adminChoice) {

                                // ADD PRODUCT
                                case 1:

                                    System.out.println("1. Electronics");
                                    System.out.println("2. Clothing");
                                    System.out.println("3. Grocery");
                                    System.out.print("Choose category: ");

                                    int category = readInt(sc);

                                    System.out.print("Product ID: ");
                                    int id = readInt(sc);

                                    System.out.print("Product Name: ");
                                    String name = sc.nextLine();

                                    System.out.print("Price: ");
                                    double price = readDouble(sc);

                                    System.out.print("Quantity: ");
                                    int quantity = readInt(sc);

                                    if (category == 1) {

                                        System.out.print("Warranty years: ");
                                        int warranty = readInt(sc);

                                        productService.addProduct(
                                            new Electronics(
                                                id, name, price,
                                                quantity, warranty
                                            )
                                        );

                                    } else if (category == 2) {

                                        System.out.print("Size: ");
                                        String size = sc.nextLine();

                                        productService.addProduct(
                                            new Clothing(
                                                id, name, price,
                                                quantity, size
                                            )
                                        );

                                    } else if (category == 3) {

                                        System.out.print("Expiry date: ");
                                        String expiry = sc.nextLine();

                                        productService.addProduct(
                                            new Grocery(
                                                id, name, price,
                                                quantity, expiry
                                            )
                                        );

                                    } else {

                                        System.out.println("Invalid category!");
                                        break;
                                    }

                                    saveAll(
                                        storeData,
                                        productService,
                                        orderService
                                    );

                                    break;

                                // VIEW PRODUCTS
                                case 2:

                                    productService.viewProducts();
                                    break;

                                // REMOVE PRODUCT
                                case 3:

                                    System.out.print("Enter Product ID: ");

                                    int removeId = readInt(sc);

                                    Product removeProduct =
                                        productService.searchProduct(removeId);

                                    if (removeProduct != null) {

                                        productService.removeProduct(removeId);

                                        saveAll(
                                            storeData,
                                            productService,
                                            orderService
                                        );

                                    } else {

                                        System.out.println("Product not found!");
                                    }

                                    break;

                                // VIEW ORDERS
                                case 4:

                                    orderService.viewOrders();
                                    break;

                                // LOGOUT
                                case 5:

                                    System.out.println("Admin logged out.");
                                    break;

                                default:

                                    System.out.println("Invalid choice!");
                            }

                        } while (adminChoice != 5);

                    } else {

                        System.out.println("Invalid admin login!");
                    }

                    break;

                // CUSTOMER LOGIN
                case 2:

                    System.out.print("Enter Customer Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    Customer loggedInCustomer = null;

                    for (Customer c : customers) {

                        if (c.login(email, password)) {

                            loggedInCustomer = c;
                            break;
                        }
                    }

                    if (loggedInCustomer != null) {

                        System.out.println(
                            "\nWelcome, " +
                            loggedInCustomer.getName() + "!"
                        );

                        int customerChoice;

                        do {

                            System.out.println("\n--- CUSTOMER MENU ---");
                            System.out.println("1. View Products");
                            System.out.println("2. Search Product");
                            System.out.println("3. Add to Cart");
                            System.out.println("4. View Cart");
                            System.out.println("5. Place Order");
                            System.out.println("6. View Account Details");
                            System.out.println("7. Logout");
                            System.out.print("Enter choice: ");

                            customerChoice = readInt(sc);

                            switch (customerChoice) {

                                // VIEW PRODUCTS
                                case 1:

                                    productService.viewProducts();
                                    break;

                                // SEARCH PRODUCT
                                case 2:

                                    System.out.print("Enter Product Name: ");
                                    String searchName = sc.nextLine();

                                    productService.searchProductByName(
                                        searchName
                                    );

                                    break;

                                // ADD TO CART
                                case 3:

                                    System.out.print("Enter Product ID: ");
                                    int productId = readInt(sc);

                                    Product product =
                                        productService.searchProduct(productId);

                                    if (product != null) {

                                        System.out.print("Enter quantity: ");
                                        int qty = readInt(sc);

                                        loggedInCustomer.getCart()
                                            .addToCart(product, qty);

                                        saveAll(
                                            storeData,
                                            productService,
                                            orderService
                                        );

                                    } else {

                                        System.out.println("Product not found!");
                                    }

                                    break;

                                // VIEW CART
                                case 4:

                                    loggedInCustomer.getCart().viewCart();
                                    break;

                                // PLACE ORDER
                                case 5:

                                    double total =
                                        loggedInCustomer.getCart().getTotal();

                                    if (total > 0) {

                                        System.out.println(
                                            "Total: Rs. " + total
                                        );

                                        System.out.println("1. UPI Payment");
                                        System.out.println("2. Card Payment");
                                        System.out.print("Choose payment: ");

                                        int paymentChoice = readInt(sc);

                                        Payment payment = null;

                                        if (paymentChoice == 1) {

                                            payment = new UpiPayment();

                                        } else if (paymentChoice == 2) {

                                            payment = new CardPayment();
                                        }

                                        if (payment != null) {

                                            payment.pay(total);

                                            orderService.placeOrder(
                                                loggedInCustomer,
                                                loggedInCustomer.getCart()
                                            );

                                            saveAll(
                                                storeData,
                                                productService,
                                                orderService
                                            );

                                        } else {

                                            System.out.println(
                                                "Invalid payment choice!"
                                            );
                                        }

                                    } else {

                                        System.out.println("Cart is empty!");
                                    }

                                    break;

                                // ACCOUNT DETAILS
                                case 6:

                                    loggedInCustomer.viewAccountDetails();
                                    break;

                                // LOGOUT
                                case 7:

                                    System.out.println("Customer logged out.");
                                    break;

                                default:

                                    System.out.println("Invalid choice!");
                            }

                        } while (customerChoice != 7);

                    } else {

                        System.out.println("Invalid customer login!");
                    }

                    break;

                // CUSTOMER REGISTRATION
                case 3:

                    System.out.println("\n--- CUSTOMER REGISTRATION ---");

                    System.out.print("Enter Your Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter Your Email: ");
                    String newEmail = sc.nextLine();

                    boolean emailExists = false;

                    for (Customer c : customers) {

                        if (c.getEmail().equalsIgnoreCase(newEmail)) {

                            emailExists = true;
                            break;
                        }
                    }

                    if (newName.trim().isEmpty()
                            || newEmail.trim().isEmpty()) {

                        System.out.println(
                            "Name and email cannot be empty!"
                        );

                    } else if (emailExists) {

                        System.out.println("Email already registered!");

                    } else {

                        System.out.print("Create Password: ");
                        String newPassword = sc.nextLine();

                        if (newPassword.trim().isEmpty()) {

                            System.out.println(
                                "Password cannot be empty!"
                            );

                        } else {

                            Customer newCustomer = new Customer(
                                customerCounter,
                                newName,
                                newEmail,
                                newPassword
                            );

                            customers.add(newCustomer);

                            customerCounter++;

                            storeData.setCustomerCounter(
                                customerCounter
                            );

                            saveAll(
                                storeData,
                                productService,
                                orderService
                            );

                            System.out.println("Registration successful!");

                            System.out.println(
                                "Your Customer ID: " +
                                (customerCounter - 1)
                            );
                        }
                    }

                    break;

                // EXIT
                case 4:

                    saveAll(
                        storeData,
                        productService,
                        orderService
                    );

                    System.out.println(
                        "Thank you for using our E-Commerce System!"
                    );

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
