package com.kodewala.ecommerce.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Order
{
	// Order details
	private final int orderId;
	private final int customerId;
	private final List<CartItem> cartItems;
	private final double totalAmount;
	private OrderStatus orderStatus;
	private final LocalDateTime orderDate;

	// Available order statuses
	public enum OrderStatus
		{
		PLACED, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
		}

	// Initializes order details
	public Order(int orderId, int customerId, List<CartItem> cartItems, double totalAmount)
		{
			if (orderId <= 0)
			{
				throw new IllegalArgumentException("Invalid order ID.");
			}

			if (customerId <= 0)
			{
				throw new IllegalArgumentException("Invalid customer ID.");
			}

			if (cartItems == null || cartItems.isEmpty())
			{
				throw new IllegalArgumentException("Order must contain at least one item.");
			}

			if (!Double.isFinite(totalAmount) || totalAmount <= 0)
			{
				throw new IllegalArgumentException("Invalid order amount.");
			}

			this.orderId = orderId;
			this.customerId = customerId;
			this.cartItems = copyCartItems(cartItems);
			this.totalAmount = totalAmount;
			this.orderStatus = OrderStatus.PLACED;
			this.orderDate = LocalDateTime.now();
		}

	// Creates separate copies of cart items
	private static List<CartItem> copyCartItems(List<CartItem> items)
	{
		List<CartItem> copiedItems = new ArrayList<>();

		for (CartItem item : items)
		{
			if (item == null)
			{
				throw new IllegalArgumentException("Cart item cannot be null.");
			}

			CartItem copiedItem = new CartItem(
					item.getProductId(), item.getProductName(), item.getPrice(), item.getQuantity()
			);

			copiedItems.add(copiedItem);
		}

		return copiedItems;
	}

	public int getOrderId()
	{
		return orderId;
	}

	public int getCustomerId()
	{
		return customerId;
	}

	// Returns a separate copy of order items
	public List<CartItem> getCartItems()
	{
		return copyCartItems(cartItems);
	}

	public double getTotalAmount()
	{
		return totalAmount;
	}

	public OrderStatus getOrderStatus()
	{
		return orderStatus;
	}

	public LocalDateTime getOrderDate()
	{
		return orderDate;
	}

	// Updates order status
	public void setOrderStatus(OrderStatus orderStatus)
	{
		this.orderStatus = Objects.requireNonNull(orderStatus, "Order status cannot be null.");
	}

	// Compares orders using order ID
	@Override
	public boolean equals(Object obj)
	{
		if (this == obj)
		{
			return true;
		}

		if (obj == null || getClass() != obj.getClass())
		{
			return false;
		}

		Order other = (Order) obj;
		return orderId == other.orderId;
	}

	// Generates hash code using order ID
	@Override
	public int hashCode()
	{
		return Integer.hashCode(orderId);
	}

	@Override
	public String toString()
	{
		return "Order ID: " + orderId + ", Customer ID: " + customerId + ", Items: " + cartItems + ", Total Amount: "
				+ totalAmount + ", Order Status: " + orderStatus + ", Order Date: " + orderDate;
	}
}
