package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.model.Customer;

public class CustomerRepository
{

	// Store customer using customer ID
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

	// Find customer by ID
	public Customer findById(int customerId)
	{
		return customers.get(customerId);
	}

	// Finds customer by email
	public Customer findByEmail(String email)
	{

		for (Customer customer : customers.values())
		{

			if (customer.getEmail().equalsIgnoreCase(email.trim()))
			{
				return customer;
			}
		}

		return null;
	}

	// Find customer by mobile number
	public Customer findByMobile(String mobile)
	{

		for (Customer customer : customers.values())
		{

			if (customer.getMobile().equals(mobile.trim()))
			{
				return customer;
			}
		}

		return null;
	}
}
