package com.kodewala.ecommerce.service;

import java.util.List;

import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.repository.CustomerRepository;

public class CustomerService
{

	// Repository reference
	private final CustomerRepository customerRepository;

	// Generate unique customer IDs
	private int nextCustomerId = 101;

	// Initializes CustomerRepository
	public CustomerService(CustomerRepository customerRepository)
		{
			this.customerRepository = customerRepository;
		}

	// Registers a new customer
	public Customer registerCustomer(String name, String email, String mobile, String address)
	{

		if (name == null || name.trim().isEmpty())
		{
			throw new IllegalArgumentException("Customer name cannot be empty.");
		}

		if (email == null || email.trim().isEmpty())
		{
			throw new IllegalArgumentException("Customer email cannot be empty.");
		}

		 if (mobile == null || mobile.trim().isEmpty())
		 {
		 throw new IllegalArgumentException("Customer mobile cannot be empty.");
		 }

//		if (mobile == null || !mobile.matches("[0-9]{10}") || mobile.trim().isEmpty())
//		{
//			throw new IllegalArgumentException("Mobile number must be exactly 10 digits.");
//		}

		if (address == null || address.trim().isEmpty())
		{
			throw new IllegalArgumentException("Customer address cannot be empty.");
		}

		// Check duplicate email
		if (customerRepository.findByEmail(email.trim()) != null)
		{
			throw new IllegalArgumentException("Email is already registered.");
		}

		// Check duplicate mobile
		if (customerRepository.findByMobile(mobile.trim()) != null)
		{
			throw new IllegalArgumentException("Mobile number is already registered.");
		}

		// Generate unique customer ID
		int customerId = nextCustomerId++;

		Customer customer = new Customer(customerId, name, email, mobile, address);

		customerRepository.addCustomer(customer);

		return customer;
	}

	// Searches customer by ID
	public Customer searchCustomerById(int customerId) throws CustomerNotFoundException
	{

		Customer customer = customerRepository.findById(customerId);

		if (customer == null)
		{
			throw new CustomerNotFoundException("Customer not found with ID: " + customerId);
		}

		return customer;
	}

	// Return all customers
	public List<Customer> getAllCustomers()
	{
		return customerRepository.getAllCustomers();
	}

	// Update customer address
	public void updateCustomerAddress(int customerId, String newAddress) throws CustomerNotFoundException
	{

		if (newAddress == null || newAddress.trim().isEmpty())
		{
			throw new IllegalArgumentException("Customer address cannot be empty.");
		}

		Customer customer = searchCustomerById(customerId);

		customer.setAddress(newAddress);
	}
}
