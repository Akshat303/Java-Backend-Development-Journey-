package com.kodewala.ecommerce.model;

public class Customer
{
	// Customer details
	private final int customerId;
	private String name;
	private final String email;
	private final String mobile;
	private String address;

	// Initializes customer details
	public Customer(int customerId, String name, String email, String mobile, String address)
		{
			if (customerId <= 0)
			{
				throw new IllegalArgumentException("Customer ID must be greater than zero.");
			}

			if (name == null || name.trim().isEmpty() || email == null || email.trim().isEmpty() || mobile == null
					|| !mobile.matches("[0-9]{10}") || address == null || address.trim().isEmpty())
			{
				throw new IllegalArgumentException("Invalid customer details.");
			}

			this.customerId = customerId;
			this.name = name.trim();
			this.email = email.trim();
			this.mobile = mobile.trim();
			this.address = address.trim();
		}

	// Returns customer ID
	public int getCustomerId()
	{
		return customerId;
	}

	// Returns customer name
	public String getName()
	{
		return name;
	}

	// Returns customer email
	public String getEmail()
	{
		return email;
	}

	// Returns customer mobile number
	public String getMobile()
	{
		return mobile;
	}

	// Returns customer address
	public String getAddress()
	{
		return address;
	}

	// Updates customer name
	public void setName(String name)
	{
		if (name == null || name.trim().isEmpty())
		{
			throw new IllegalArgumentException("Customer name cannot be empty.");
		}

		this.name = name.trim();
	}

	// Updates customer address
	public void setAddress(String address)
	{
		if (address == null || address.trim().isEmpty())
		{
			throw new IllegalArgumentException("Customer address cannot be empty.");
		}

		this.address = address.trim();
	}

	// Returns customer details
	@Override
	public String toString()
	{
		return "Customer ID: " + customerId + ", Name: " + name + ", Email: " + email + ", Mobile: " + mobile
				+ ", Address: " + address;
	}

	// Compares customers using customer ID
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

		Customer customer = (Customer) obj;

		return customerId == customer.customerId;
	}

	// Generates hash code using customer ID
	@Override
	public int hashCode()
	{
		return Integer.hashCode(customerId);
	}
}
