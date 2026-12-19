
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

			this.orderRepository = orderRepository;
			this.cartService = cartService;
			this.productService = productService;
			this.customerService = customerService;
		}

	// Places a new order
	public Order placeOrder(int customerId) throws CustomerNotFoundException, InvalidOrderException,
			ProductNotFoundException, InvalidQuantityException, InsufficientStockException
	{

		// Check whether customer exists
		customerService.searchCustomerById(customerId);

		// Get customer's cart items
		List<CartItem> cartItems = cartService.viewCart(customerId);

		if (cartItems.isEmpty())
		{
			throw new InvalidOrderException("Cannot place order. Cart is empty.");
		}

		// Validate stock and calculate total amount
		double totalAmount = 0;

		for (CartItem item : cartItems)
		{

			if (item.getQuantity() <= 0)
			{
				throw new InvalidQuantityException("Invalid quantity for product: " + item.getProductId());
			}

			Product product = productService.searchProductById(item.getProductId());

			if (item.getQuantity() > product.getQuantity())
			{
				throw new InsufficientStockException("Insufficient stock for: " + product.getProductName());
			}

			totalAmount += item.calculateTotalPrice();
		}

		// Create order
		int orderId = nextOrderId++;

		Order order = new Order(orderId, customerId, cartItems, totalAmount);

		// Save order
		orderRepository.addOrder(order);

		// Reduce product stock
		for (CartItem item : cartItems)
		{

			Product product = productService.searchProductById(item.getProductId());

			int remainingStock = product.getQuantity() - item.getQuantity();

			productService.updateProductQuantity(item.getProductId(), remainingStock);
		}

		// Clear cart after successful order
		cartService.clearCart(customerId);

		return order;
	}

	// Finds order using Order ID
	public Order getOrderById(int orderId) throws InvalidOrderException
	{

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

		customerService.searchCustomerById(customerId);

		return orderRepository.findByCustomerId(customerId);
	}

	// Cancels an order and restores product stock
	public void cancelOrder(int orderId, int customerId)
			throws InvalidOrderException, ProductNotFoundException, CustomerNotFoundException, InvalidQuantityException
	{

		customerService.searchCustomerById(customerId);

		Order order = getOrderById(orderId);

		if (order.getCustomerId() != customerId)
		{
			throw new InvalidOrderException("This order does not belong to this customer.");
		}

		if (order.getOrderStatus() == OrderStatus.CANCELLED)
		{
			throw new InvalidOrderException("Order is already cancelled.");
		}

		if (order.getOrderStatus() == OrderStatus.SHIPPED || order.getOrderStatus() == OrderStatus.DELIVERED)
		{
			throw new InvalidOrderException("Shipped or delivered orders cannot be cancelled.");
		}

		// Restore product stock
		for (CartItem item : order.getCartItems())
		{

			Product product = productService.searchProductById(item.getProductId());

			int updatedStock = product.getQuantity() + item.getQuantity();

			productService.updateProductQuantity(item.getProductId(), updatedStock);
		}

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

		boolean validTransition = (currentStatus == OrderStatus.PLACED && newStatus == OrderStatus.CONFIRMED)
				|| (currentStatus == OrderStatus.CONFIRMED && newStatus == OrderStatus.SHIPPED)
				|| (currentStatus == OrderStatus.SHIPPED && newStatus == OrderStatus.DELIVERED);

		if (!validTransition)
		{
			throw new InvalidOrderException("Invalid order status transition: " + currentStatus + " to " + newStatus);
		}

		order.setOrderStatus(newStatus);
	}

}
