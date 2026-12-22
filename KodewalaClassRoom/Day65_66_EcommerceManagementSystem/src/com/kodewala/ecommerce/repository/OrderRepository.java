
package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.model.Order;

public class OrderRepository
{
	// Stores orders using Order ID
	private final Map<Integer, Order> orders = new HashMap<>();

	// Stores Order IDs using Customer ID
	private final Map<Integer, List<Integer>> ordersByCustomer = new HashMap<>();

	// Adds a new order
	public void addOrder(Order order)
	{
		if (order == null)
		{
			throw new IllegalArgumentException("Order cannot be null.");
		}

		int orderId = order.getOrderId();
		int customerId = order.getCustomerId();

		if (orderId <= 0)
		{
			throw new IllegalArgumentException("Order ID must be positive.");
		}

		if (customerId <= 0)
		{
			throw new IllegalArgumentException("Customer ID must be positive.");
		}

		// Prevents duplicate Order ID
		if (orders.containsKey(orderId))
		{
			throw new IllegalArgumentException("Order ID already exists: " + orderId);
		}

		// Stores order
		orders.put(orderId, order);

		// Updates Customer Order index
		ordersByCustomer.computeIfAbsent(customerId, key -> new ArrayList<>()).add(orderId);
	}

	// Returns all orders
	public List<Order> getAllOrders()
	{
		return new ArrayList<>(orders.values());
	}

	// Finds an order by ID
	public Order findById(int orderId)
	{
		return orders.get(orderId);
	}

	// Returns orders of a specific customer
	public List<Order> findByCustomerId(int customerId)
	{
		List<Order> customerOrders = new ArrayList<>();

		List<Integer> orderIds = ordersByCustomer.get(customerId);

		if (orderIds == null)
		{
			return customerOrders;
		}

		for (Integer orderId : orderIds)
		{
			Order order = orders.get(orderId);

			if (order != null)
			{
				customerOrders.add(order);
			}
		}

		return customerOrders;
	}
}
