package com.kodewala.ecommerce.main;

import java.util.List;
import java.util.Scanner;

import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Order;

import com.kodewala.ecommerce.repository.ProductRepository;
import com.kodewala.ecommerce.repository.CustomerRepository;
import com.kodewala.ecommerce.repository.OrderRepository;

import com.kodewala.ecommerce.service.ProductService;
import com.kodewala.ecommerce.service.CustomerService;
import com.kodewala.ecommerce.service.CartService;
import com.kodewala.ecommerce.service.OrderService;
import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.exception.InvalidQuantityException;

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

			int choice = readChoice();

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

			default:
				System.err.println("Invalid choice. Please try again.");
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

		orderService = new OrderService(orderRepository, cartService, productService, customerService);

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

			customerService.registerCustomer("Akshat Srivastava", "ak@gmail.com", "9876543210", "Dhanbad");

			customerService.registerCustomer("Annu ", "an@gmail.com", "9876543211", "Mumabi");

//			System.out.println("\nSample data loaded successfully.");

		}
		catch (InvalidQuantityException e)
		{

			System.err.println("Sample data error: " + e.getMessage());
		}
	}

	// Reads menu choice
	private static int readChoice()
	{

		System.out.print("Enter your choice: ");

		try
		{
			return Integer.parseInt(scanner.nextLine());

		}
		catch (NumberFormatException e)
		{
			return -1;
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

			int choice = readChoice();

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

			default:
				System.err.println("Invalid choice. Please try again.");
			}
		}
	}

	// Adds a new product
	private static void addProduct()
	{

		try
		{

			System.out.print("Enter Product Name: ");
			String name = scanner.nextLine();

			System.out.print("Enter Category: ");
			String category = scanner.nextLine();

			System.out.print("Enter Price: ");
			double price = Double.parseDouble(scanner.nextLine());

			System.out.print("Enter Quantity: ");
			int quantity = Integer.parseInt(scanner.nextLine());

			System.out.print("Enter Brand: ");
			String brand = scanner.nextLine();

			Product product = productService.addProduct(name, category, price, quantity, brand);

			System.out.println("\nProduct added successfully!");
			System.out.println("Generated Product ID: " + product.getProductId());

		}
		catch (NumberFormatException e)
		{

			System.out.println("Please enter valid numeric values.");

		}
		catch (InvalidQuantityException | IllegalArgumentException e)
		{

			System.err.println("Sorry: " + e.getMessage());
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

		int choice = readChoice();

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

		default:
			System.out.println("Invalid choice.");
		}
	}

	private static void searchProductById()
	{

		try
		{

			System.out.print("Enter Product ID: ");
			String productId = scanner.nextLine();

			Product product = productService.searchProductById(productId);

			System.out.println(product);

		}
		catch (Exception e)
		{

			System.err.println("Sorry: " + e.getMessage());
		}
	}

	private static void searchProductByName()
	{

		System.out.print("Enter Product Name: ");
		String name = scanner.nextLine();

		List<Product> products = productService.searchProductByName(name);

		if (products.isEmpty())
		{
			System.out.println("No matching products found.");
			return;
		}

		for (Product product : products)
		{
			System.out.println(product);
		}
	}

	private static void searchProductByCategory()
	{

		System.out.print("Enter Category: ");
		String category = scanner.nextLine();

		List<Product> products = productService.searchProductByCategory(category);

		if (products.isEmpty())
		{
			System.out.println("No matching products found.");
			return;
		}

		for (Product product : products)
		{
			System.out.println(product);
		}
	}

	// Updates product price or quantity
	private static void updateProduct()
	{

		try
		{

			System.out.print("Enter Product ID: ");
			String productId = scanner.nextLine();

			System.out.println("\n1. Update Price");
			System.out.println("2. Update Quantity");

			int choice = readChoice();

			if (choice == 1)
			{

				System.out.print("Enter New Price: ");
				double price = Double.parseDouble(scanner.nextLine());

				productService.updateProductPrice(productId, price);

				System.out.println("Product price updated successfully.");

			}
			else if (choice == 2)
			{

				System.out.print("Enter New Quantity: ");
				int quantity = Integer.parseInt(scanner.nextLine());

				productService.updateProductQuantity(productId, quantity);

				System.out.println("Product quantity updated successfully.");

			}
			else
			{

				System.out.println("Invalid choice.");
			}

		}
		catch (NumberFormatException e)
		{

			System.out.println("Please enter a valid number.");

		}
		catch (Exception e)
		{

			System.err.println("Sorry: " + e.getMessage());
		}
	}

	// Deletes a product
	private static void deleteProduct()
	{

		try
		{

			System.out.print("Enter Product ID to delete: ");
			String productId = scanner.nextLine();

			productService.deleteProduct(productId);

			System.out.println("Product deleted successfully.");

		}
		catch (Exception e)
		{

			System.err.println("Sorry: " + e.getMessage());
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

			int choice = readChoice();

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

			default:
				System.out.println("Invalid choice.");
			}
		}
	}

	// Registers a new customer
	private static void registerCustomer()
	{

		try
		{

			System.out.println("\n========== CUSTOMER REGISTRATION ==========");

			System.out.print("Enter Name: ");
			String name = scanner.nextLine();

			System.out.print("Enter Email: ");
			String email = scanner.nextLine();

			System.out.print("Enter Mobile: ");
			String mobile = scanner.nextLine();

			// String mobile;
			// while (true)
			// {
			// mobile = scanner.nextLine().trim();
			//
			// if (mobile.matches("[0-9]{10}"))
			// {
			// break;
			// }
			//
			// System.err.println("Invalid mobile number! Please enter exactly 10 digits.");
			// System.out.print("Enter Mobile again: ");
			// }

			System.out.print("Enter Address: ");
			String address = scanner.nextLine();

			Customer customer = customerService.registerCustomer(name, email, mobile, address);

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

		try
		{

			System.out.print("\nEnter Customer ID: ");
			int customerId = Integer.parseInt(scanner.nextLine());

			Customer customer = customerService.searchCustomerById(customerId);

			System.out.println("\nWelcome, " + customer.getName() + "!");

			customerDashboard(customerId);

		}
		catch (NumberFormatException e)
		{

			System.out.println("Please enter a valid Customer ID.");

		}
		catch (Exception e)
		{

			System.err.println("Login error: " + e.getMessage());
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

			int choice = readChoice();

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

				default:
					System.out.println("Invalid choice.");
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

		System.out.print("Enter Product ID: ");
		String productId = scanner.nextLine().trim();

		// Validate product before asking quantity
		Product product = productService.searchProductById(productId);

		System.out.println("Product found: " + product.getProductName());

		System.out.print("Enter Quantity: ");
		int quantity = Integer.parseInt(scanner.nextLine());

		cartService.addToCart(customerId, productId, quantity);

		System.out.println("Product added to cart successfully.");
	}

	// Displays customer cart
	private static void viewCustomerCart(int customerId)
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
	private static void removeProductFromCart(int customerId)
	{

		System.out.print("Enter Product ID to remove: ");
		String productId = scanner.nextLine();

		cartService.removeFromCart(customerId, productId);

		System.out.println("Product removed from cart.");
	}

	// Increases cart item quantity
	private static void increaseCartQuantity(int customerId) throws Exception
	{

		System.out.print("Enter Product ID: ");
		String productId = scanner.nextLine();

		cartService.increaseQuantity(customerId, productId);

		System.out.println("Cart quantity increased.");
	}

	// Decreases cart item quantity
	private static void decreaseCartQuantity(int customerId)
	{

		System.out.print("Enter Product ID: ");
		String productId = scanner.nextLine();

		cartService.decreaseQuantity(customerId, productId);

		System.out.println("Cart quantity decreased.");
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

	// Cancel customer order
	private static void cancelCustomerOrder(int customerId) throws Exception
	{

		System.out.print("Enter Order ID to cancel: ");
		int orderId = Integer.parseInt(scanner.nextLine());

		orderService.cancelOrder(orderId, customerId);

		System.out.println("Order cancelled successfully.");
	}
}
