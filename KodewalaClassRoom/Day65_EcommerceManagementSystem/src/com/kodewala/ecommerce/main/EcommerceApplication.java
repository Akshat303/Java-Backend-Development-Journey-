
package com.kodewala.ecommerce.main;

import java.util.List;
import java.util.Scanner;

import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Order.OrderStatus;

import com.kodewala.ecommerce.repository.ProductRepository;
import com.kodewala.ecommerce.repository.CustomerRepository;
import com.kodewala.ecommerce.repository.OrderRepository;

import com.kodewala.ecommerce.service.ProductService;
import com.kodewala.ecommerce.service.CustomerService;
import com.kodewala.ecommerce.service.CartService;
import com.kodewala.ecommerce.service.OrderService;

import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.exception.InvalidQuantityException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.InvalidOrderException;

public class EcommerceApplication
{
    private static final Scanner scanner = new Scanner(System.in);

    private static ProductService productService;
    private static CustomerService customerService;
    private static CartService cartService;
    private static OrderService orderService;

    public static void main(String[] args)
    {
        initializeServices();

        while (true)
        {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Admin Panel");
            System.out.println("2. Customer Panel");
            System.out.println("3. Exit");

            int choice = readChoice(1, 3);

            switch (choice)
            {
                case 1:
                    adminMenu();
                    break;

                case 2:
                    customerMenu();
                    break;

                case 3:
                    System.out.println("Thank you for using E-Commerce System.");
                    scanner.close();
                    return;
            }
        }
    }

    // Initializes repositories and services
    private static void initializeServices()
    {
        ProductRepository productRepository = new ProductRepository();
        CustomerRepository customerRepository = new CustomerRepository();
        OrderRepository orderRepository = new OrderRepository();

        productService = new ProductService(productRepository);
        customerService = new CustomerService(customerRepository);
        cartService = new CartService(productService);

        orderService = new OrderService(
            orderRepository,
            cartService,
            productService,
            customerService
        );

        loadSampleData();
    }

    // Loads sample products and customers
    private static void loadSampleData()
    {
        try
        {
            productService.addProduct("iPhone 16", "Electronics", 75000, 10, "Apple");
            productService.addProduct("Galaxy S25", "Electronics", 65000, 15, "Samsung");
            productService.addProduct("HP Laptop", "Laptop", 55000, 8, "HP");
            productService.addProduct("Dell Mouse", "Accessories", 800, 25, "Dell");
            productService.addProduct("OnePlus 13", "Electronics", 60000, 12, "OnePlus");

            customerService.registerCustomer(
                "Akshat Srivastava", "ak@gmail.com", "9876543210", "Dhanbad"
            );

            customerService.registerCustomer(
                "Annu", "an@gmail.com", "9876543211", "Mumbai"
            );
        }
        catch (InvalidQuantityException e)
        {
            System.err.println("Sample data error: " + e.getMessage());
        }
    }

    // Reads a menu choice within the given range
    private static int readChoice(int min, int max)
    {
        while (true)
        {
            System.out.print("Enter your choice: ");

            try
            {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                if (choice >= min && choice <= max)
                {
                    return choice;
                }

                System.err.println(
                    "Invalid choice! Please select between " + min + " and " + max + "."
                );
            }
            catch (NumberFormatException e)
            {
                System.err.println("Invalid input! Please enter a number.");
            }
        }
    }

    // Reads non-empty text
    private static String readRequiredText(String message)
    {
        while (true)
        {
            System.out.print(message);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty())
            {
                return value;
            }

            System.err.println("Input cannot be empty. Please try again.");
        }
    }

    // Reads and validates email, including duplicate check
    private static String readEmail()
    {
        while (true)
        {
            String email = readRequiredText("Enter Email: ");

            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
            {
                System.err.println("Invalid email format. Please enter a valid email.");
                continue;
            }

            if (customerService.isEmailAlreadyRegistered(email))
            {
                System.err.println("Email is already registered. Please try another email.");
                continue;
            }

            return email;
        }
    }

    // Reads a valid 10-digit mobile number
    private static String readMobile()
    {
        while (true)
        {
            String mobile = readRequiredText("Enter Mobile: ");

            if (!mobile.matches("[0-9]{10}"))
            {
                System.err.println("Invalid mobile number! Please enter exactly 10 digits.");
                continue;
            }

            if (customerService.isMobileAlreadyRegistered(mobile))
            {
                System.err.println("Mobile number is already registered. Please enter another number.");
                continue;
            }

            return mobile;
        }
    }

    // Reads a positive price
    private static double readPositivePrice(String message)
    {
        while (true)
        {
            System.out.print(message);

            try
            {
                double price = Double.parseDouble(scanner.nextLine().trim());

                if (Double.isFinite(price) && price > 0)
                {
                    return price;
                }

                System.err.println("Price must be greater than zero.");
            }
            catch (NumberFormatException e)
            {
                System.err.println("Please enter a valid numeric price.");
            }
        }
    }

    // Reads a positive quantity
    private static int readPositiveQuantity(String message)
    {
        while (true)
        {
            System.out.print(message);

            try
            {
                int quantity = Integer.parseInt(scanner.nextLine().trim());

                if (quantity > 0)
                {
                    return quantity;
                }

                System.err.println("Quantity must be greater than zero.");
            }
            catch (NumberFormatException e)
            {
                System.err.println("Please enter a valid whole number.");
            }
        }
    }

    // Reads a non-negative quantity
    private static int readNonNegativeQuantity(String message)
    {
        while (true)
        {
            System.out.print(message);

            try
            {
                int quantity = Integer.parseInt(scanner.nextLine().trim());

                if (quantity >= 0)
                {
                    return quantity;
                }

                System.err.println("Quantity cannot be negative.");
            }
            catch (NumberFormatException e)
            {
                System.err.println("Please enter a valid whole number.");
            }
        }
    }

    // Reads a positive ID
    private static int readPositiveId(String message)
    {
        while (true)
        {
            System.out.print(message);

            try
            {
                int id = Integer.parseInt(scanner.nextLine().trim());

                if (id > 0)
                {
                    return id;
                }

                System.err.println("ID must be greater than zero.");
            }
            catch (NumberFormatException e)
            {
                System.err.println("Please enter a valid numeric ID.");
            }
        }
    }

    // ================= ADMIN PANEL =================

    private static void adminMenu()
    {
        while (true)
        {
            System.out.println("\n========== ADMIN PANEL ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. View All Customers");
            System.out.println("7. View All Orders");
            System.out.println("8. Back to Main Menu");

            int choice = readChoice(1, 8);

            switch (choice)
            {
                case 1:
                    addProduct();
                    break;

                case 2:
                    viewAllProducts();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    updateProduct();
                    break;

                case 5:
                    deleteProduct();
                    break;

                case 6:
                    viewAllCustomers();
                    break;

                case 7:
                    viewAllOrders();
                    break;

                case 8:
                    return;
            }
        }
    }

    // Adds a new product
    private static void addProduct()
    {
        try
        {
            System.out.println("\n========== ADD PRODUCT ==========");

            String category = readRequiredText("Enter Category: ");
            String brand = readRequiredText("Enter Brand: ");

            String name;

            while (true)
            {
                name = readRequiredText("Enter Product Name: ");

                if (productService.isDuplicateProduct(name, brand, category))
                {
                    System.err.println(
                        "This product already exists with the same name, brand and category."
                    );
                    System.err.println("Please enter another Product Name.");
                    continue;
                }

                break;
            }

            double price = readPositivePrice("Enter Price: ");
            int quantity = readPositiveQuantity("Enter Quantity: ");

            Product product = productService.addProduct(
                name, category, price, quantity, brand
            );

            System.out.println("\nProduct added successfully!");
            System.out.println("Generated Product ID: " + product.getProductId());
        }
        catch (InvalidQuantityException | IllegalArgumentException e)
        {
            System.err.println("Product error: " + e.getMessage());
        }
    }

    // Displays all products
    private static void viewAllProducts()
    {
        List<Product> products = productService.getAllProducts();

        if (products.isEmpty())
        {
            System.out.println("No products available.");
            return;
        }

        System.out.println("\n========== ALL PRODUCTS ==========");

        for (Product product : products)
        {
            System.out.println(product);
        }
    }

    // Searches products
    private static void searchProduct()
    {
        System.out.println("\n========== SEARCH PRODUCT ==========");
        System.out.println("1. Search by Product ID");
        System.out.println("2. Search by Product Name");
        System.out.println("3. Search by Category");

        int choice = readChoice(1, 3);

        switch (choice)
        {
            case 1:
                searchProductById();
                break;

            case 2:
                searchProductByName();
                break;

            case 3:
                searchProductByCategory();
                break;
        }
    }

    // Searches product by ID
    private static void searchProductById()
    {
        while (true)
        {
            String productId = readRequiredText("Enter Product ID: ");

            try
            {
                Product product = productService.searchProductById(productId);
                System.out.println(product);
                return;
            }
            catch (ProductNotFoundException e)
            {
                System.err.println(e.getMessage());
                System.err.println("Please enter the Product ID again.");
            }
        }
    }

    // Searches product by name
    private static void searchProductByName()
    {
        while (true)
        {
            String name = readRequiredText("Enter Product Name: ");

            List<Product> products = productService.searchProductByName(name);

            if (products.isEmpty())
            {
                System.err.println("No matching products found. Please try again.");
                continue;
            }

            for (Product product : products)
            {
                System.out.println(product);
            }

            return;
        }
    }

    // Searches product by category
    private static void searchProductByCategory()
    {
        while (true)
        {
            String category = readRequiredText("Enter Category: ");

            List<Product> products = productService.searchProductByCategory(category);

            if (products.isEmpty())
            {
                System.err.println("No matching products found. Please try again.");
                continue;
            }

            for (Product product : products)
            {
                System.out.println(product);
            }

            return;
        }
    }

    // Updates product price or quantity
    private static void updateProduct()
    {
        while (true)
        {
            String productId = readRequiredText("Enter Product ID: ");

            try
            {
                productService.searchProductById(productId);
            }
            catch (ProductNotFoundException e)
            {
                System.err.println(e.getMessage());
                System.err.println("Please enter the Product ID again.");
                continue;
            }

            System.out.println("\n1. Update Price");
            System.out.println("2. Update Quantity");

            int choice = readChoice(1, 2);

            try
            {
                if (choice == 1)
                {
                    double price = readPositivePrice("Enter New Price: ");
                    productService.updateProductPrice(productId, price);

                    System.out.println("Product price updated successfully.");
                }
                else
                {
                    int quantity = readNonNegativeQuantity("Enter New Quantity: ");
                    productService.updateProductQuantity(productId, quantity);

                    System.out.println("Product quantity updated successfully.");
                }

                return;
            }
            catch (ProductNotFoundException | InvalidQuantityException | IllegalArgumentException e)
            {
                System.err.println("Update error: " + e.getMessage());
                return;
            }
        }
    }

    // Deletes a product
    private static void deleteProduct()
    {
        while (true)
        {
            String productId = readRequiredText("Enter Product ID to delete: ");

            try
            {
                productService.deleteProduct(productId);

                System.out.println("Product deleted successfully.");
                return;
            }
            catch (ProductNotFoundException e)
            {
                System.err.println(e.getMessage());
                System.err.println("Please enter the Product ID again.");
            }
        }
    }

    // Displays all customers
    private static void viewAllCustomers()
    {
        List<Customer> customers = customerService.getAllCustomers();

        if (customers.isEmpty())
        {
            System.out.println("No customers registered.");
            return;
        }

        System.out.println("\n========== ALL CUSTOMERS ==========");

        for (Customer customer : customers)
        {
            System.out.println(customer);
        }
    }

    // Displays all orders
    private static void viewAllOrders()
    {
        List<Order> orders = orderService.getAllOrders();

        if (orders.isEmpty())
        {
            System.out.println("No orders available.");
            return;
        }

        System.out.println("\n========== ALL ORDERS ==========");

        for (Order order : orders)
        {
            System.out.println(order);
        }
    }

    // ================= CUSTOMER PANEL =================

    private static void customerMenu()
    {
        while (true)
        {
            System.out.println("\n========== CUSTOMER PANEL ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Back to Main Menu");

            int choice = readChoice(1, 3);

            switch (choice)
            {
                case 1:
                    registerCustomer();
                    break;

                case 2:
                    loginCustomer();
                    break;

                case 3:
                    return;
            }
        }
    }

    // Registers a new customer
    private static void registerCustomer()
    {
        System.out.println("\n========== CUSTOMER REGISTRATION ==========");

        try
        {
            String name = readRequiredText("Enter Name: ");
            String email = readEmail();
            String mobile = readMobile();
            String address = readRequiredText("Enter Address: ");

            Customer customer = customerService.registerCustomer(
                name, email, mobile, address
            );

            System.out.println("Customer registered successfully!");
            System.out.println("Your Customer ID: " + customer.getCustomerId());
        }
        catch (Exception e)
        {
            System.err.println("Registration error: " + e.getMessage());
        }
    }

    // Logs in customer using customer ID
    private static void loginCustomer()
    {
        while (true)
        {
            int customerId = readPositiveId("Enter Customer ID: ");

            try
            {
                Customer customer = customerService.searchCustomerById(customerId);

                System.out.println("\nWelcome, " + customer.getName() + "!");

                customerDashboard(customerId);
                return;
            }
            catch (CustomerNotFoundException e)
            {
                System.err.println(e.getMessage());
                System.err.println("Please enter the Customer ID again.");
            }
        }
    }

    // Customer dashboard
    private static void customerDashboard(int customerId)
    {
        while (true)
        {
            System.out.println("\n========== CUSTOMER DASHBOARD ==========");
            System.out.println("1. View All Products");
            System.out.println("2. Search Product");
            System.out.println("3. Add Product to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Remove Product from Cart");
            System.out.println("6. Increase Cart Quantity");
            System.out.println("7. Decrease Cart Quantity");
            System.out.println("8. Place Order");
            System.out.println("9. View My Orders");
            System.out.println("10. Cancel Order");
            System.out.println("11. Logout");

            int choice = readChoice(1, 11);

            try
            {
                switch (choice)
                {
                    case 1:
                        viewAllProducts();
                        break;

                    case 2:
                        searchProduct();
                        break;

                    case 3:
                        addProductToCart(customerId);
                        break;

                    case 4:
                        viewCustomerCart(customerId);
                        break;

                    case 5:
                        removeProductFromCart(customerId);
                        break;

                    case 6:
                        increaseCartQuantity(customerId);
                        break;

                    case 7:
                        decreaseCartQuantity(customerId);
                        break;

                    case 8:
                        placeCustomerOrder(customerId);
                        break;

                    case 9:
                        viewCustomerOrders(customerId);
                        break;

                    case 10:
                        cancelCustomerOrder(customerId);
                        break;

                    case 11:
                        System.out.println("Logged out successfully.");
                        return;
                }
            }
            catch (Exception e)
            {
                System.err.println("Sorry: " + e.getMessage());
            }
        }
    }

    // Adds product to customer cart
    private static void addProductToCart(int customerId) throws Exception
    {
        Product product;

        while (true)
        {
            String productId = readRequiredText("Enter Product ID: ");

            try
            {
                product = productService.searchProductById(productId);

                System.out.println("Product found: " + product.getProductName());
                break;
            }
            catch (ProductNotFoundException e)
            {
                System.err.println(e.getMessage());
                System.err.println("Please enter the Product ID again.");
            }
        }

        while (true)
        {
            int quantity = readPositiveQuantity("Enter Quantity: ");

            try
            {
                cartService.addToCart(
                    customerId, product.getProductId(), quantity
                );

                System.out.println("Product added to cart successfully.");
                return;
            }
            catch (InvalidQuantityException | InsufficientStockException e)
            {
                System.err.println(e.getMessage());
                System.err.println("Please enter the Quantity again.");
            }
        }
    }

    // Displays customer cart
    private static void viewCustomerCart(int customerId) throws ProductNotFoundException
    {
        List<CartItem> cartItems = cartService.viewCart(customerId);

        if (cartItems.isEmpty())
        {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("\n========== YOUR CART ==========");

        for (CartItem item : cartItems)
        {
            System.out.println(item);
        }

        System.out.println("-------------------------------");
        System.out.println("Cart Total: " + cartService.calculateCartTotal(customerId));
    }

    // Removes product from cart
    private static void removeProductFromCart(int customerId) throws ProductNotFoundException
    {
        if (cartService.viewCart(customerId).isEmpty())
        {
            System.err.println("Your cart is empty. Nothing to remove.");
            return;
        }

        while (true)
        {
            String productId = readRequiredText("Enter Product ID to remove: ");

            try
            {
                cartService.removeFromCart(customerId, productId);

                System.out.println("Product removed from cart successfully.");
                return;
            }
            catch (IllegalArgumentException e)
            {
                System.err.println(e.getMessage());
                System.err.println("Please enter the Product ID again.");
            }
        }
    }

    // Increases cart item quantity
    private static void increaseCartQuantity(int customerId) throws ProductNotFoundException
    {
        if (cartService.viewCart(customerId).isEmpty())
        {
            System.err.println("Your cart is empty. Nothing to increase.");
            return;
        }

        while (true)
        {
            String productId = readRequiredText("Enter Product ID: ");

            try
            {
                cartService.increaseQuantity(customerId, productId);

                System.out.println("Cart quantity increased.");
                return;
            }
            catch (InsufficientStockException e)
            {
                System.err.println(e.getMessage());
                return;
            }
            catch (ProductNotFoundException e)
            {
                System.err.println(e.getMessage());
                return;
            }
            catch (IllegalArgumentException e)
            {
                System.err.println(e.getMessage());
                System.err.println("Please enter the Product ID again.");
            }
        }
    }

    // Decreases cart item quantity
    private static void decreaseCartQuantity(int customerId) throws ProductNotFoundException
    {
        if (cartService.viewCart(customerId).isEmpty())
        {
            System.err.println("Your cart is empty. Nothing to decrease.");
            return;
        }

        while (true)
        {
            String productId = readRequiredText("Enter Product ID: ");

            try
            {
                cartService.decreaseQuantity(customerId, productId);

                System.out.println("Decrease request processed.");
                return;
            }
            catch (IllegalArgumentException e)
            {
                System.err.println(e.getMessage());
                System.err.println("Please enter the Product ID again.");
            }
        }
    }

    // Places customer order
    private static void placeCustomerOrder(int customerId) throws Exception
    {
        Order order = orderService.placeOrder(customerId);

        System.out.println("\nOrder placed successfully!");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Total Amount: " + order.getTotalAmount());
        System.out.println("Order Status: " + order.getOrderStatus());
        System.out.println("Order Date: " + order.getOrderDate());
    }

    // Displays customer's orders
    private static void viewCustomerOrders(int customerId) throws CustomerNotFoundException
    {
        List<Order> orders = orderService.getCustomerOrders(customerId);

        if (orders.isEmpty())
        {
            System.out.println("You have not placed any orders yet.");
            return;
        }

        System.out.println("\n========== MY ORDERS ==========");

        for (Order order : orders)
        {
            System.out.println(order);
        }
    }

    // Cancels customer order
    private static void cancelCustomerOrder(int customerId)
    {
        int orderId;

        while (true)
        {
            orderId = readPositiveId("Enter Order ID to cancel: ");

            try
            {
                orderService.getOrderById(orderId);
                break;
            }
            catch (InvalidOrderException e)
            {
                System.err.println(e.getMessage());
                System.err.println("Please enter a valid Order ID.");
            }
        }

        try
        {
            Order order = orderService.getOrderById(orderId);

            if (order.getCustomerId() != customerId)
            {
                System.err.println("You cannot cancel another customer's order.");
                return;
            }

            OrderStatus status = order.getOrderStatus();

            if (status == OrderStatus.CANCELLED)
            {
                System.err.println("This order is already cancelled.");
                return;
            }

            if (status == OrderStatus.SHIPPED || status == OrderStatus.DELIVERED)
            {
                System.err.println("A shipped or delivered order cannot be cancelled.");
                return;
            }

            orderService.cancelOrder(orderId, customerId);

            System.out.println("Order cancelled successfully.");
        }
        catch (InvalidOrderException | ProductNotFoundException |
               CustomerNotFoundException | InvalidQuantityException e)
        {
            System.err.println("Order cancellation failed: " + e.getMessage());
        }
    }
}
