package com.kodewala.ecommerce.model;

public class Product
{
	// Product attributes
	private final String productId;
	private final String productName;
	private final String category;
	private double price;
	private int quantity;
	private final String brand;

	// Initializes product details
	public Product(String productId, String productName, String category, double price, int quantity, String brand)
		{
			if (productId == null || productId.trim().isEmpty())
			{
				throw new IllegalArgumentException("Product ID cannot be empty.");
			}

			if (productName == null || productName.trim().isEmpty() || category == null || category.trim().isEmpty()
					|| brand == null || brand.trim().isEmpty())
			{
				throw new IllegalArgumentException("Product details cannot be empty.");
			}

			if (Double.isNaN(price) || Double.isInfinite(price) || price <= 0)
			{
				throw new IllegalArgumentException("Price must be greater than zero.");
			}

			if (quantity < 0)
			{
				throw new IllegalArgumentException("Quantity cannot be negative.");
			}

			this.productId = productId;
			this.productName = productName;
			this.category = category;
			this.price = price;
			this.quantity = quantity;
			this.brand = brand;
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

	// Returns product category
	public String getCategory()
	{
		return category;
	}

	// Returns product price
	public double getPrice()
	{
		return price;
	}

	// Returns available quantity
	public int getQuantity()
	{
		return quantity;
	}

	// Returns product brand
	public String getBrand()
	{
		return brand;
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

	// Updates available quantity
	public void setQuantity(int quantity)
	{
		if (quantity < 0)
		{
			throw new IllegalArgumentException("Quantity cannot be negative.");
		}

		this.quantity = quantity;
	}

	// Returns product details
	@Override
	public String toString()
	{
		return "Product ID: " + productId + ", Name: " + productName + ", Category: " + category + ", Price: " + price
				+ ", Quantity: " + quantity + ", Brand: " + brand;
	}

	// Compares products using product ID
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

		Product product = (Product) obj;

		return productId.equals(product.productId);
	}

	// Generates hash code using product ID
	@Override
	public int hashCode()
	{
		return productId.hashCode();
	}
}
