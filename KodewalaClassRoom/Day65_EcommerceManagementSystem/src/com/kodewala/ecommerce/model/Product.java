package com.kodewala.ecommerce.model;

public class Product
{

	// Product attributes
	private final int productId; // Product ID cannot be changed after object creation.
	private String productName;
	private String category;
	private double price;
	private int quantity;
	private String brand;

	// Constructor
	public Product(int productId, String productName, String category, double price, int quantity, String brand)
		{
			this.productId = productId;
			this.productName = productName;
			this.category = category;
			this.price = price;
			this.quantity = quantity;
			this.brand = brand;
		}

	// Getter 

	/**
	 * @return the productId
	 * 
	 * no setter for productId
	 * b/c no modification of the product ID after initialization.
	 */

	// public int getProductId()
	// {
	// return productId;
	// }

	/**
	 * @return the productName
	 */
	public String getProductName()
	{
		return productName;
	}

	/**
	 * @return the category
	 */
	public String getCategory()
	{
		return category;
	}

	/**
	 * @return the price
	 */
	public double getPrice()
	{
		return price;
	}

	/**
	 * @return the Quantity
	 */
	public int getQuantity()
	{
		return quantity;
	}
	
//	Setter

	/**
	 * @return the brand
	 */
	public String getBrand()
	{
		return brand;
	}

	/**
	 * @param productName the productName to set
	 */
	public void setProductName(String productName)
	{
		this.productName = productName;
	}

	/**
	 * @param category the category to set
	 */
	public void setCategory(String category)
	{
		this.category = category;
	}

	/**
	 * @param price the price to set
	 */
	public void setPrice(double price)
	{
		this.price = price;
	}

	/**
	 * @param quanity the quantity to set
	 */
	public void setQuantity(int quantity)
	{
		this.quantity = quantity;
	}

	/**
	 * @param brand the brand to set
	 */
	public void setBrand(String brand)
	{
		this.brand = brand;
	}

	// String representation of Product object
	@Override
	public String toString()
	{
		return 
				"Product ID: " + productId + 
				", Name: " + productName + 
				", Category: " + category + 
				", Price: " + price + 
				", Quantity: " + quantity + 
				", Brand: " + brand;
	}

}
