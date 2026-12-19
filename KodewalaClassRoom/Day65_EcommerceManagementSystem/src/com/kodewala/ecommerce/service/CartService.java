package com.kodewala.ecommerce.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.InvalidQuantityException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Product;

public class CartService
{

	// Stores separate cart items for each customer
	private final Map<Integer, List<CartItem>> carts = new HashMap<>();

	// Used to find products and check stock
	private final ProductService productService;

	// Initializes ProductService
	public CartService(ProductService productService)
		{
			this.productService = productService;
		}

	// Adds a product to the customer's cart
	public void addToCart(int customerId, String productId, int quantity)
			throws ProductNotFoundException, InvalidQuantityException, InsufficientStockException
	{

		if (quantity <= 0)
		{
			throw new InvalidQuantityException("Quantity must be greater than zero.");
		}

		Product product = productService.searchProductById(productId.trim());

		List<CartItem> cartItems = carts.get(customerId);

		if (cartItems == null)
		{
			cartItems = new ArrayList<>();
			carts.put(customerId, cartItems);
		}

		CartItem existingItem = findCartItem(cartItems, productId);

		int currentQuantity = 0;

		if (existingItem != null)
		{
			currentQuantity = existingItem.getQuantity();
		}

		int totalQuantity = currentQuantity + quantity;

		if (totalQuantity > product.getQuantity())
		{
			throw new InsufficientStockException("Available stock is only " + product.getQuantity());
		}

		if (existingItem != null)
		{
			existingItem.setQuantity(totalQuantity);
		}
		else
		{
			CartItem cartItem = new CartItem(
					product.getProductId(), product.getProductName(), product.getPrice(), quantity
			);

			cartItems.add(cartItem);
		}
	}

	// Finds a product inside the customer's cart
	private CartItem findCartItem(List<CartItem> cartItems, String productId)
	{

		for (CartItem item : cartItems)
		{
			if (item.getProductId().equalsIgnoreCase(productId))
			{
				return item;
			}
		}

		return null;
	}

	// Removes a product from the customer's cart
	public void removeFromCart(int customerId, String productId)
	{

		List<CartItem> cartItems = carts.get(customerId);

		if (cartItems == null)
		{
			throw new IllegalArgumentException("Cart is empty.");
		}

		CartItem cartItem = findCartItem(cartItems, productId);

		if (cartItem == null)
		{
			throw new IllegalArgumentException("Product not found in cart: " + productId);
		}

		cartItems.remove(cartItem);
	}

	// Increases product quantity by one
	public void increaseQuantity(int customerId, String productId)
			throws ProductNotFoundException, InsufficientStockException
	{

		List<CartItem> cartItems = carts.get(customerId);

		if (cartItems == null)
		{
			throw new IllegalArgumentException("Cart is empty.");
		}

		CartItem cartItem = findCartItem(cartItems, productId);

		if (cartItem == null)
		{
			throw new IllegalArgumentException("Product not found in cart: " + productId);
		}

		Product product = productService.searchProductById(productId);

		if (cartItem.getQuantity() + 1 > product.getQuantity())
		{
			throw new InsufficientStockException("No more stock available for " + product.getProductName());
		}

		cartItem.setQuantity(cartItem.getQuantity() + 1);
	}

	// Decreases product quantity by one
	public void decreaseQuantity(int customerId, String productId)
	{

		List<CartItem> cartItems = carts.get(customerId);

		if (cartItems == null)
		{
			throw new IllegalArgumentException("Cart is empty.");
		}

		CartItem cartItem = findCartItem(cartItems, productId);

		if (cartItem == null)
		{
			throw new IllegalArgumentException("Product not found in cart: " + productId);
		}

		if (cartItem.getQuantity() == 1)
		{
			cartItems.remove(cartItem);
		}
		else
		{
			cartItem.setQuantity(cartItem.getQuantity() - 1);
		}
	}

	// Returns all items in the customer's cart
	public List<CartItem> viewCart(int customerId)
	{

		List<CartItem> cartItems = carts.get(customerId);

		if (cartItems == null)
		{
			return new ArrayList<>();
		}

		return new ArrayList<>(cartItems);
	}

	// Calculates the total cart amount
	public double calculateCartTotal(int customerId)
	{

		double total = 0;

		List<CartItem> cartItems = carts.get(customerId);

		if (cartItems == null)
		{
			return total;
		}

		for (CartItem item : cartItems)
		{
			total += item.calculateTotalPrice();
		}

		return total;
	}

	// Clears the customer's cart
	public void clearCart(int customerId)
	{
		carts.remove(customerId);
	}
}
