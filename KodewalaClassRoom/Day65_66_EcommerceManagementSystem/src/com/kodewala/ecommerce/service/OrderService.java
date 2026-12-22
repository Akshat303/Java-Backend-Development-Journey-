package com.kodewala.ecommerce.service;

import java.util.List;

import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.InvalidOrderException;
import com.kodewala.ecommerce.exception.InvalidQuantityException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;

import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Order.OrderStatus;
import com.kodewala.ecommerce.model.Product;

import com.kodewala.ecommerce.repository.OrderRepository;

public class OrderService
{
	// Repository reference
	private final OrderRepository orderRepository;

	// Service references
	private final CartService cartService;
	private final ProductService productService;
	private final CustomerService customerService;

	// Generates unique order IDs
	private int nextOrderId = 1001;

	// Initializes required dependencies
	public OrderService(
			OrderRepository orderRepository, CartService cartService, ProductService productService,
			CustomerService customerService
	)
		{
			if (orderRepository == null || cartService == null || productService == null || customerService == null)
			{
				throw new IllegalArgumentException("OrderService dependencies cannot be null.");
			}

			this.orderRepository = orderRepository;
			this.cartService = cartService;
			this.productService = productService;
			this.customerService = customerService;
		}

	// Places a new order
	public Order placeOrder(int customerId) throws CustomerNotFoundException, InvalidOrderException,
			ProductNotFoundException, InvalidQuantityException, InsufficientStockException
	{
		// Validate customer
		if (customerId <= 0)
		{
			throw new InvalidOrderException("Invalid Customer ID.");
		}

		customerService.searchCustomerById(customerId);

		// Get customer's cart items
		List<CartItem> cartItems = cartService.viewCart(customerId);

		if (cartItems.isEmpty())
		{
			throw new InvalidOrderException("Cannot place order. Cart is empty.");
		}

		double totalAmount = 0;

		// Validate all products and calculate total amount
		for (CartItem item : cartItems)
		{
			if (item == null)
			{
				throw new InvalidOrderException("Invalid item found in cart.");
			}

			if (item.getQuantity() <= 0)
			{
				throw new InvalidQuantityException("Invalid quantity in cart.");
			}

			Product product = productService.searchProductById(item.getProductId());

			if (product.getQuantity() < item.getQuantity())
			{
				throw new InsufficientStockException(
						"Insufficient stock for: " + product.getProductName() + ". Available stock: "
								+ product.getQuantity()
				);
			}

			if (!Double.isFinite(item.calculateTotalPrice()))
			{
				throw new InvalidOrderException("Invalid item price in cart.");
			}

			totalAmount += item.calculateTotalPrice();

			if (!Double.isFinite(totalAmount))
			{
				throw new InvalidOrderException("Invalid order total amount.");
			}
		}

		// Generate order ID without incrementing immediately
		int orderId = nextOrderId;

		// Create order
		Order order = new Order(orderId, customerId, cartItems, totalAmount);

		// Reduce product stock after validation
		for (CartItem item : cartItems)
		{
			Product product = productService.searchProductById(item.getProductId());

			int remainingStock = product.getQuantity() - item.getQuantity();

			productService.updateProductQuantity(item.getProductId(), remainingStock);
		}

		// Save order after stock update
		orderRepository.addOrder(order);

		// Increment ID only after successful order creation
		nextOrderId++;

		// Clear cart after successful order
		cartService.clearCart(customerId);

		return order;
	}

	// Finds order using Order ID
	public Order getOrderById(int orderId) throws InvalidOrderException
	{
		if (orderId <= 0)
		{
			throw new InvalidOrderException("Order ID must be greater than zero.");
		}

		Order order = orderRepository.findById(orderId);

		if (order == null)
		{
			throw new InvalidOrderException("Order not found with ID: " + orderId);
		}

		return order;
	}

	// Returns all orders
	public List<Order> getAllOrders()
	{
		return orderRepository.getAllOrders();
	}

	// Returns orders of a particular customer
	public List<Order> getCustomerOrders(int customerId) throws CustomerNotFoundException
	{
		if (customerId <= 0)
		{
			throw new IllegalArgumentException("Invalid Customer ID.");
		}

		customerService.searchCustomerById(customerId);

		return orderRepository.findByCustomerId(customerId);
	}

	// Cancels an order and restores product stock
	public void cancelOrder(int orderId, int customerId)
			throws InvalidOrderException, ProductNotFoundException, CustomerNotFoundException, InvalidQuantityException
	{
		// Validate customer
		customerService.searchCustomerById(customerId);

		// Find order
		Order order = getOrderById(orderId);

		// Check order ownership
		if (order.getCustomerId() != customerId)
		{
			throw new InvalidOrderException("This order does not belong to this customer.");
		}

		// Check whether order can be cancelled
		if (order.getOrderStatus() == OrderStatus.CANCELLED)
		{
			throw new InvalidOrderException("Order is already cancelled.");
		}

		if (order.getOrderStatus() == OrderStatus.SHIPPED || order.getOrderStatus() == OrderStatus.DELIVERED)
		{
			throw new InvalidOrderException("Shipped or delivered orders cannot be cancelled.");
		}

		List<CartItem> orderedItems = order.getCartItems();

		if (orderedItems == null || orderedItems.isEmpty())
		{
			throw new InvalidOrderException("Order does not contain any products.");
		}

		// First validate all products before restoring any stock
		for (CartItem item : orderedItems)
		{
			if (item == null || item.getQuantity() <= 0)
			{
				throw new InvalidQuantityException("Invalid quantity found in order.");
			}

			Product product = productService.searchProductById(item.getProductId());

			long updatedStock = (long) product.getQuantity() + item.getQuantity();

			if (updatedStock > Integer.MAX_VALUE)
			{
				throw new InvalidOrderException("Stock restoration exceeds maximum allowed quantity.");
			}
		}

		// Restore stock after all products have been validated
		for (CartItem item : orderedItems)
		{
			Product product = productService.searchProductById(item.getProductId());

			int updatedStock = product.getQuantity() + item.getQuantity();

			productService.updateProductQuantity(item.getProductId(), updatedStock);
		}

		// Update order status after stock restoration
		order.setOrderStatus(OrderStatus.CANCELLED);
	}

	// Updates order status
	public void updateOrderStatus(int orderId, OrderStatus newStatus) throws InvalidOrderException
	{
		Order order = getOrderById(orderId);

		if (newStatus == null)
		{
			throw new InvalidOrderException("Order status cannot be null.");
		}

		OrderStatus currentStatus = order.getOrderStatus();

		if (currentStatus == OrderStatus.CANCELLED)
		{
			throw new InvalidOrderException("Cancelled order status cannot be changed.");
		}

		// Only allows the next valid status
		boolean validTransition = (currentStatus == OrderStatus.PLACED && newStatus == OrderStatus.CONFIRMED)

				||

				(currentStatus == OrderStatus.CONFIRMED && newStatus == OrderStatus.SHIPPED)

				||

				(currentStatus == OrderStatus.SHIPPED && newStatus == OrderStatus.DELIVERED);

		if (!validTransition)
		{
			throw new InvalidOrderException("Invalid order status transition: " + currentStatus + " to " + newStatus);
		}

		order.setOrderStatus(newStatus);
	}
}
