# Java E-Commerce Management System

## Project Overview

The Java E-Commerce Management System is a console-based application developed using Java. It provides separate Admin and Customer modules to manage products and perform basic online shopping operations.

The Admin can add and remove products, view available products, and view customer orders. Customers can register, log in, search for products, manage their shopping cart, place orders, and view their account details.

The application uses file handling to save data and maintain records between program executions.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java File Handling
- Visual Studio Code
- PowerShell

## Features

### Admin Module
- Admin Login
- Add Product
- View Products
- Remove Product
- View Orders
- Logout

### Customer Module
- Customer Registration
- Customer Login
- View Products
- Search Product
- Add to Cart
- View Cart
- Place Order
- View Account Details
- Logout

### Data Management
- Customer registration and login validation
- Prevent duplicate email registration
- Save application data
- Maintain product and order information

## Project Structure

```text
E-COMMERCE MANAGEMENT SYSTEM/
│
├── src/
│   ├── main/
│   ├── model/
│   └── other Java files
│
├── out/
│
├── screenshots/
│   ├── main-menu.png
│   └── Admin menu.png
│
├── ecommerce_data.dat
│
└── README.md
```

## Application Output

### 1. Main Menu

```text
===== JAVA E-COMMERCE SYSTEM =====

1. Admin Login
2. Customer Login
3. Customer Registration
4. Exit
```

### 2. Admin Menu

```text
--- ADMIN MENU ---

1. Add Product
2. View Products
3. Remove Product
4. View Orders
5. Logout
```

### 3. Customer Menu

```text
Welcome, Jeevitha!

--- CUSTOMER MENU ---

1. View Products
2. Search Product
3. Add to Cart
4. View Cart
5. Place Order
6. View Account Details
7. Logout
```

### 4. Customer Registration

```text
Enter Your Name: Deepika
Enter Your Email: deepika@gmail.com

Email already registered!
```

The system checks whether an email address is already registered.

### 5. Exit and Data Saving

```text
===== JAVA E-COMMERCE SYSTEM =====

1. Admin Login
2. Customer Login
3. Customer Registration
4. Exit

Enter choice: 4

Data saved successfully!
Thank you for using our E-Commerce System!
```

## Screenshots

### Main Menu

![Main Menu](screenshots/main-menu.png)

### Admin Menu

![Admin Menu](screenshots/Admin%20menu.png)

## How to Run the Project

### Prerequisites

- Java JDK installed
- Visual Studio Code
- Java Extension Pack

### Steps to Execute

1. Open the project folder in VS Code.
2. Open the terminal.
3. Compile the Java source files if necessary.
4. Run the following command:

```powershell
java -cp out main.Main
```

5. Select an option from the main menu.
6. Log in as Admin or Customer, or register a new customer.
7. Follow the instructions displayed in the terminal.

## Learning Outcomes

- Understanding Java programming.
- Implementing Object-Oriented Programming.
- Working with file handling.
- Developing login and registration functionality.
- Managing products and inventory.
- Implementing shopping cart operations.
- Understanding order management and data persistence.

## Future Enhancements

- Develop a graphical user interface.
- Integrate a database.
- Add online payment functionality.
- Implement product ratings and reviews.
- Develop a web-based shopping platform.

## Author

**Jeevitha S.**

Computer Science and Engineering Student
