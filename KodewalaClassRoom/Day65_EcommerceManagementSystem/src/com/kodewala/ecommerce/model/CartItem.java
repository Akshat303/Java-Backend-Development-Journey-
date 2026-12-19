
package com.kodewala.ecommerce.model;

public class CartItem
{

	// Product details
	private final String productId;
	private String productName;
	private double price;
	private int quantity;

	// Initializes cart item details
	public CartItem(String productId, String productName, double price, int quantity)
		{

			this.productId = productId;
			this.productName = productName;
			this.price = price;
			this.quantity = quantity;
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

	// Returns the product price
	public double getPrice()
	{
		return price;
	}

	// Returns the selected quantity
	public int getQuantity()
	{
		return quantity;
	}

	// Updates the product name
	public void setProductName(String productName)
	{
		this.productName = productName;
	}

	// Updates the product price
	public void setPrice(double price)
	{
		this.price = price;
	}

	// Updates the selected quantity
	public void setQuantity(int quantity)
	{
		this.quantity = quantity;
	}

	// Calculates the total price of the cart item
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
