# ElectroMart – Electronics E-Commerce Management System

ElectroMart is a Java-based electronics e-commerce management system developed using Object-Oriented Programming (OOP), JDBC, Maven, and MySQL.

The system allows customers to browse electronics products, manage shopping carts, place orders, select payment and delivery methods, and receive order receipts. Administrators can manage the products available in the store.

## Project Objectives

- Develop an electronics e-commerce management system using Java.
- Apply Object-Oriented Programming principles.
- Implement customer registration and authentication.
- Manage different categories of electronics products.
- Implement shopping cart and order management.
- Support multiple payment and delivery methods.
- Store and retrieve application data using MySQL.

## Technologies Used

- **Programming Language:** Java 21
- **IDE:** IntelliJ IDEA
- **Build Tool:** Maven
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **Version Control:** Git and GitHub

## Main Features

### 1. Customer Management
- Customer registration.
- Secure password hashing.
- Customer login and authentication.

### 2. Product Management
- Add and display electronics products.
- Support different product categories:
  - Phones
  - Laptops
  - Computer Accessories
  - Electronic Components
  - Digital Products
  - Subscription Products

### 3. Shopping Cart
- Add products to a shopping cart.
- Update product quantities.
- Remove products.
- Calculate cart totals.
- Clear the cart after successful checkout.

### 4. Order Management
- Create customer orders.
- Calculate order subtotals and totals.
- Apply discounts.
- Track order statuses.
- Manage product inventory and stock restoration when payment fails.

### 5. Payment Methods
The system supports two simulated payment methods:
- M-Pesa
- Bank Transfer

**Note:** Payments are simulated for demonstration purposes. The system does not connect to live payment providers.

### 6. Delivery Management
The system supports:
- Physical Delivery
- Digital Delivery
- Subscription Activation

### 7. Receipt Generation
- Generate order receipts.
- Display purchased products and quantities.
- Display order totals, discounts, payment references, and delivery details.

## Object-Oriented Programming Concepts

The project demonstrates the following OOP principles:

- **Encapsulation:** Private fields and public methods are used to control access to object data.
- **Inheritance:** Classes such as Customer and Administrator inherit from User.
- **Polymorphism:** Different product, payment, and delivery implementations provide their own behaviours.
- **Abstraction:** Abstract classes such as User and Product define common structures.
- **Interfaces:** Payment and Delivery define contracts implemented by different classes.
- **Composition:** Shopping carts contain cart items, while orders contain order items.

## Database

The application uses MySQL with the database name:

`electromart_db`

The database contains the following main tables:

1. users
2. products
3. shopping_carts
4. cart_items
5. orders
6. order_items
7. payments
8. deliveries

JDBC and prepared statements are used for database operations.

## Project Structure

```text
ElectroMart/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/electromart/
│   │           ├── app/
│   │           ├── model/
│   │           ├── cart/
│   │           ├── order/
│   │           ├── payment/
│   │           ├── delivery/
│   │           ├── service/
│   │           ├── repository/
│   │           ├── database/
│   │           ├── receipt/
│   │           ├── util/
│   │           └── exception/
│   │
│   └── test/
│
├── pom.xml
├── .gitignore
└── README.md
```

## Installation and Setup

### Requirements
- Java Development Kit (JDK) 21 or later.
- IntelliJ IDEA.
- Maven.
- MySQL Server.

### 1. Clone the Repository

```bash
git clone https://github.com/Mwambela-Charles/CharlyElectroMart.git
```

### 2. Open the Project

Open the cloned ElectroMart folder in IntelliJ IDEA and allow Maven to load the dependencies.

### 3. Create the Database

Create a MySQL database named:

```sql
CREATE DATABASE electromart_db;
```

Create the required tables using the project's database schema.

### 4. Configure Database Credentials

Configure these environment variables in your IntelliJ run configuration:

```text
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
```

Do not put actual database credentials in the source code or commit them to GitHub.

### 5. Run the Application

Run the `Main.java` class located in:

`com.electromart.app`

## Testing

The project was tested for the following operations:

- Customer registration and login.
- Administrator authentication.
- Product creation and retrieval.
- Shopping cart operations.
- Order creation and checkout.
- M-Pesa and Bank Transfer payment simulations.
- Physical, digital, and subscription delivery.
- Receipt generation.
- Inventory validation and stock restoration after failed payment.
- Database record verification.

## Future Improvements

Possible future enhancements include:

- Integration with real M-Pesa and bank payment APIs.
- Development of a graphical user interface.
- Email notifications for orders.
- Online product image management.
- Advanced administrator reporting and order management.

## Author

**Developer:** Mwambela Charles

## License

This project was developed for academic and educational purposes.
