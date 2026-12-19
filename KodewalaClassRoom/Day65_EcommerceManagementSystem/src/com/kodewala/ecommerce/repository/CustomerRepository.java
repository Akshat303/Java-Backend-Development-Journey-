package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.model.Customer;

public class CustomerRepository
{

	// Stores customers using customer ID
	private final Map<Integer, Customer> customers = new HashMap<>();

	// Adds a new customer
	public void addCustomer(Customer customer)
	{
		customers.put(customer.getCustomerId(), customer);
	}

	// Returns all customers
	public List<Customer> getAllCustomers()
	{
		return new ArrayList<>(customers.values());
	}

	// Finds a customer by ID
	public Customer findById(int customerId)
	{
		return customers.get(customerId);
	}
}
