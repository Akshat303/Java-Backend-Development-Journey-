package com.kodewala.ecommerce.model;

public class CartItem
{
	// Product details
	private final String productId;
	private final String productName;
	private double price;
	private int quantity;

	// Initializes cart item details
	public CartItem(String productId, String productName, double price, int quantity)
		{
			if (productId == null || productId.trim().isEmpty() || productName == null || productName.trim().isEmpty())
			{
				throw new IllegalArgumentException("Product details cannot be empty.");
			}

			if (Double.isNaN(price) || Double.isInfinite(price) || price <= 0)
			{
				throw new IllegalArgumentException("Price must be greater than zero.");
			}

			if (quantity <= 0)
			{
				throw new IllegalArgumentException("Quantity must be greater than zero.");
			}

			this.productId = productId;
			this.productName = productName;
			this.price = price;
			this.quantity = quantity;
		}

	// Returns product ID
	public String getProductId()
	{
		return productId;
	}

	// Returns product name
	public String getProductName()
	{
		return productName;
	}

	// Returns product price
	public double getPrice()
	{
		return price;
	}

	// Returns selected quantity
	public int getQuantity()
	{
		return quantity;
	}

	// Updates product price
	public void setPrice(double price)
	{
		if (Double.isNaN(price) || Double.isInfinite(price) || price <= 0)
		{
			throw new IllegalArgumentException("Price must be greater than zero.");
		}

		this.price = price;
	}

	// Updates selected quantity
	public void setQuantity(int quantity)
	{
		if (quantity <= 0)
		{
			throw new IllegalArgumentException("Quantity must be greater than zero.");
		}

		this.quantity = quantity;
	}

	// Calculates total price
	public double calculateTotalPrice()
	{
		return price * quantity;
	}

	// Returns cart item details
	@Override
	public String toString()
	{
		return "Product ID: " + productId + ", Product Name: " + productName + ", Price: " + price + ", Quantity: "
				+ quantity + ", Total Price: " + calculateTotalPrice();
	}
}
