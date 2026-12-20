package com.kodewala.ecommerce.model;

public class Product
{

	// Product attributes
	private final String productId; // Cannot be changed after initialization.
	private String productName;
	private String category;
	private double price;
	private int quantity;
	private String brand;

	// Initializes product details
	public Product(String productId, String productName, String category, double price, int quantity, String brand)
		{

			this.productId = productId;
			this.productName = productName;
			this.category = category;
			this.price = price;
			this.quantity = quantity;
			this.brand = brand;
		}

	// Returns the product ID
	public String getProductId()
	{
		return productId;
	}

	// Returns the product name
	public String getProductName()
	{
		return productName;
	}

	// Returns the product category
	public String getCategory()
	{
		return category;
	}

	// Returns the product price
	public double getPrice()
	{
		return price;
	}

	// Returns the available quantity
	public int getQuantity()
	{
		return quantity;
	}

	// Returns the product brand
	public String getBrand()
	{
		return brand;
	}

	// Updates the product name
	public void setProductName(String productName)
	{
		this.productName = productName;
	}

	// Updates the product category
	public void setCategory(String category)
	{
		this.category = category;
	}

	// Updates the product price
	public void setPrice(double price)
	{
		this.price = price;
	}

	// Updates the available quantity
	public void setQuantity(int quantity)
	{
		this.quantity = quantity;
	}

	// Updates the product brand
	public void setBrand(String brand)
	{
		this.brand = brand;
	}

	// Returns product details
	@Override
	public String toString()
	{
		return "Product ID: " + productId + ", Name: " + productName + ", Category: " + category + ", Price: " + price
				+ ", Quantity: " + quantity + ", Brand: " + brand;
	}

	/*
	 * @Override public boolean equals(Object obj) {
	 * 
	 * if (this == obj) { return true; }
	 * 
	 * if (obj == null || getClass() != obj.getClass()) { return false; }
	 * 
	 * Product product = (Product) obj;
	 * 
	 * return productId.equals(product.productId); }
	 * 
	 * @Override public int hashCode() { return productId.hashCode(); }
	 */
}
