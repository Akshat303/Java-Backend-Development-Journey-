package com.kodewala.ecommerce.service;

import java.util.List;

import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.repository.CustomerRepository;

public class CustomerService
{
	// Repository reference
	private final CustomerRepository customerRepository;

	// Generates unique customer IDs
	private int nextCustomerId = 101;

	// Initializes CustomerRepository
	public CustomerService(CustomerRepository customerRepository)
		{
			if (customerRepository == null)
			{
				throw new IllegalArgumentException("CustomerRepository cannot be null.");
			}

			this.customerRepository = customerRepository;
		}

	// Validates mobile number
	public void validateMobileNumber(String mobile)
	{
		if (mobile == null || !mobile.matches("[0-9]{10}"))
		{
			throw new IllegalArgumentException("Mobile number must be exactly 10 digits.");
		}
	}

	// Checks whether email is already registered
	public boolean isEmailAlreadyRegistered(String email)
	{
		if (email == null || email.trim().isEmpty())
		{
			return false;
		}

		return customerRepository.findByEmail(email.trim()) != null;
	}

	// Checks whether mobile number is already registered
	public boolean isMobileAlreadyRegistered(String mobile)
	{
		if (mobile == null || mobile.trim().isEmpty())
		{
			return false;
		}

		return customerRepository.findByMobile(mobile.trim()) != null;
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

		if (address == null || address.trim().isEmpty())
		{
			throw new IllegalArgumentException("Customer address cannot be empty.");
		}

		String cleanName = name.trim();
		String cleanEmail = email.trim();
		String cleanMobile = mobile == null ? "" : mobile.trim();
		String cleanAddress = address.trim();

		// Validates mobile number
		validateMobileNumber(cleanMobile);

		// Checks duplicate email
		if (isEmailAlreadyRegistered(cleanEmail))
		{
			throw new IllegalArgumentException("Email is already registered.");
		}

		// Checks duplicate mobile number
		if (isMobileAlreadyRegistered(cleanMobile))
		{
			throw new IllegalArgumentException("Mobile number is already registered.");
		}

		// Generates unique customer ID
		int customerId = nextCustomerId++;

		Customer customer = new Customer(customerId, cleanName, cleanEmail, cleanMobile, cleanAddress);

		// Saves customer in repository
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

	// Returns all customers
	public List<Customer> getAllCustomers()
	{
		return customerRepository.getAllCustomers();
	}

	// Updates customer address
	public void updateCustomerAddress(int customerId, String newAddress) throws CustomerNotFoundException
	{
		if (newAddress == null || newAddress.trim().isEmpty())
		{
			throw new IllegalArgumentException("Customer address cannot be empty.");
		}

		Customer customer = searchCustomerById(customerId);

		customer.setAddress(newAddress.trim());
	}
}
