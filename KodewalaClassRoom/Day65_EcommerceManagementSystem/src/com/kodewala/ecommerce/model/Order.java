package com.kodewala.ecommerce.model;

import java.time.LocalDateTime;
import java.util.ArrayList; // Cart items ki separate list banane ke liye.
import java.util.List; //  Multiple CartItem objects ko represent karne ke liye.

public class Order
{

	// Order details
	private final int orderId;
	private final int customerId;
	private final List<CartItem> cartItems;
	private final double totalAmount;
	private OrderStatus orderStatus;
	private final LocalDateTime orderDate;

	// Available order status
	// enum is used when a variable should have only a fixed set of allowed values.
	public enum OrderStatus
		{
		PLACED, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
		}

	// Initializes order details
	public Order(int orderId, int customerId, List<CartItem> cartItems, double totalAmount)
		{
			this.orderId = orderId;
			this.customerId = customerId;
			this.cartItems = copyCartItems(cartItems); // NullPointerException --> cart->Null
			this.totalAmount = totalAmount;
			this.orderStatus = OrderStatus.PLACED;
			this.orderDate = LocalDateTime.now();
		}

	// Creates a separate copy of cart items
	private static List<CartItem> copyCartItems(List<CartItem> items)
	{
		List<CartItem> copiedItems = new ArrayList<>();
		
		for (CartItem item : items)
		{
			CartItem copiedItem = new CartItem(
					item.getProductId(), 
					item.getProductName(), 
					item.getPrice(), 
					item.getQuantity()
			);
			copiedItems.add(copiedItem);
		}
		return copiedItems;
	}

	// Returns the order ID
	public int getOrderId()
	{
		return orderId;
	}

	// Returns the customer ID
	public int getCustomerId()
	{
		return customerId;
	}

	// Returns a copy of order items
	public List<CartItem> getCartItems()
	{
		return copyCartItems(cartItems);
	}

	// Returns the total order amount
	public double getTotalAmount()
	{
		return totalAmount;
	}

	// Returns the current order status
	public OrderStatus getOrderStatus()
	{
		return orderStatus;
	}

	// Returns the order date and time
	public LocalDateTime getOrderDate()
	{
		return orderDate;
	}

	// Updates the order status
	public void setOrderStatus(OrderStatus orderStatus)
	{
		this.orderStatus = orderStatus;
	}

	// Returns order details
	@Override
	public String toString()
	{
		return "Order ID: " + orderId + ", Customer ID: " + customerId + ", Items: " + cartItems + ", Total Amount: "
				+ totalAmount + ", Order Status: " + orderStatus + ", Order Date: " + orderDate;
	}
}
