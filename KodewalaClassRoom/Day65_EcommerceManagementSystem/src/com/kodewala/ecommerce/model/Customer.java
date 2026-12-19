
package com.kodewala.ecommerce.model;

public class Customer
{

	// Customer details
	private final int customerId;
	private String name;
	private String email;
	private String mobile;
	private String address;

	// Initializes customer details
	public Customer(int customerId, String name, String email, String mobile, String address)
		{

			this.customerId = customerId;
			this.name = name;
			this.email = email;
			this.mobile = mobile;
			this.address = address;
		}

	// Returns the customer ID
	public int getCustomerId()
	{
		return customerId;
	}

	// Returns the customer name
	public String getName()
	{
		return name;
	}

	// Returns the customer email
	public String getEmail()
	{
		return email;
	}

	// Returns the customer mobile number
	public String getMobile()
	{
		return mobile;
	}

	// Returns the customer address
	public String getAddress()
	{
		return address;
	}

	// Updates the customer name
	public void setName(String name)
	{
		this.name = name;
	}

	// Updates the customer email
	public void setEmail(String email)
	{
		this.email = email;
	}

	// Updates the customer mobile number
	public void setMobile(String mobile)
	{
		this.mobile = mobile;
	}

	// Updates the customer address
	public void setAddress(String address)
	{
		this.address = address;
	}

	// Returns customer details
	@Override
	public String toString()
	{
		return "Customer ID: " + customerId + ", Name: " + name + ", Email: " + email + ", Mobile: " + mobile
				+ ", Address: " + address;
	}
}
