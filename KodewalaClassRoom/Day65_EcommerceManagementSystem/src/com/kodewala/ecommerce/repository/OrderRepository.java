package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.model.Order;

public class OrderRepository
{

	// Stores orders using order ID
	private final Map<Integer, Order> orders = new HashMap<>();

	// Adds a new order
	public void addOrder(Order order)
	{
		orders.put(order.getOrderId(), order);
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

		for (Order order : orders.values())
		{

			if (order.getCustomerId() == customerId)
			{
				customerOrders.add(order);
			}
		}

		return customerOrders;
	}
}
