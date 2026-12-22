package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import com.kodewala.ecommerce.model.Customer;

public class CustomerRepository
{
	// Stores customers using Customer ID
	private final Map<Integer, Customer> customers = new HashMap<>();

	// Stores Customer IDs using Email
	private final Map<String, Integer> customersByEmail = new HashMap<>();

	// Stores Customer IDs using Mobile Number
	private final Map<String, Integer> customersByMobile = new HashMap<>();

	// Adds a new customer
	public void addCustomer(Customer customer)
	{
		if (customer == null)
		{
			throw new IllegalArgumentException("Customer cannot be null.");
		}

		int customerId = customer.getCustomerId();

		String email = normalize(customer.getEmail());
		String mobile = normalize(customer.getMobile());

		if (email.isEmpty() || mobile.isEmpty())
		{
			throw new IllegalArgumentException("Customer email and mobile cannot be empty.");
		}

		// Prevents duplicate Customer ID
		if (customers.containsKey(customerId))
		{
			throw new IllegalArgumentException("Customer ID already exists: " + customerId);
		}

		// Prevents duplicate Email
		if (customersByEmail.containsKey(email))
		{
			throw new IllegalArgumentException("Email already registered: " + customer.getEmail());
		}

		// Prevents duplicate Mobile Number
		if (customersByMobile.containsKey(mobile))
		{
			throw new IllegalArgumentException("Mobile number already registered.");
		}

		// Stores customer
		customers.put(customerId, customer);

		// Updates Email index
		customersByEmail.put(email, customerId);

		// Updates Mobile index
		customersByMobile.put(mobile, customerId);
	}

	// Returns all customers
	public List<Customer> getAllCustomers()
	{
		return new ArrayList<>(customers.values());
	}

	// Finds customer by ID
	public Customer findById(int customerId)
	{
		return customers.get(customerId);
	}

	// Finds customer by Email
	public Customer findByEmail(String email)
	{
		if (email == null || email.trim().isEmpty())
		{
			return null;
		}

		Integer customerId = customersByEmail.get(normalize(email));

		if (customerId == null)
		{
			return null;
		}

		return customers.get(customerId);
	}

	// Finds customer by Mobile Number
	public Customer findByMobile(String mobile)
	{
		if (mobile == null || mobile.trim().isEmpty())
		{
			return null;
		}

		Integer customerId = customersByMobile.get(normalize(mobile));

		if (customerId == null)
		{
			return null;
		}

		return customers.get(customerId);
	}

	// Normalizes text for consistent searching
	private String normalize(String value)
	{
		if (value == null)
		{
			return "";
		}

		return value.trim().toLowerCase(Locale.ROOT);
	}
}
