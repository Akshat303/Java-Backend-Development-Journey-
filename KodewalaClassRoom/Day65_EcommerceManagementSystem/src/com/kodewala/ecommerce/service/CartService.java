package com.kodewala.ecommerce.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.InvalidQuantityException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Product;

public class CartService
{
	// Stores separate product maps for each customer
	private final Map<Integer, Map<String, CartItem>> carts = new HashMap<>();

	// Used to find products and check stock
	private final ProductService productService;

	// Initializes ProductService
	public CartService(ProductService productService)
		{
			if (productService == null)
			{
				throw new IllegalArgumentException("ProductService cannot be null.");
			}

			this.productService = productService;
		}

	// Adds a product to the customer's cart
	public void addToCart(int customerId, String productId, int quantity)
			throws ProductNotFoundException, InvalidQuantityException, InsufficientStockException
	{
		if (customerId <= 0)
		{
			throw new IllegalArgumentException("Invalid Customer ID.");
		}

		if (quantity <= 0)
		{
			throw new InvalidQuantityException("Quantity must be greater than zero.");
		}

		if (productId == null || productId.trim().isEmpty())
		{
			throw new IllegalArgumentException("Product ID cannot be empty.");
		}

		Product product = productService.searchProductById(productId.trim());

		String key = normalizeProductId(product.getProductId());

		Map<String, CartItem> cartItems = carts.get(customerId);

		CartItem existingItem = null;
		int currentQuantity = 0;

		if (cartItems != null)
		{
			existingItem = cartItems.get(key);

			if (existingItem != null)
			{
				currentQuantity = existingItem.getQuantity();
			}
		}

		// Checks available stock before updating the cart
		int availableStock = product.getQuantity() - currentQuantity;

		if (quantity > availableStock)
		{
			throw new InsufficientStockException(
					"Available stock is only " + availableStock + " for " + product.getProductName() + "."
			);
		}

		if (existingItem != null)
		{
			existingItem.setPrice(product.getPrice());

			existingItem.setQuantity(currentQuantity + quantity);
		}
		else
		{
			CartItem cartItem = new CartItem(
					product.getProductId(), product.getProductName(), product.getPrice(), quantity
			);

			if (cartItems == null)
			{
				cartItems = new HashMap<>();
				carts.put(customerId, cartItems);
			}

			cartItems.put(key, cartItem);
		}
	}

	// Removes a product from the customer's cart
	public void removeFromCart(int customerId, String productId)
	{
		Map<String, CartItem> cartItems = carts.get(customerId);

		if (cartItems == null || cartItems.isEmpty())
		{
			throw new IllegalArgumentException("Cart is empty.");
		}

		if (productId == null || productId.trim().isEmpty())
		{
			throw new IllegalArgumentException("Product ID cannot be empty.");
		}

		String key = normalizeProductId(productId);

		CartItem removedItem = cartItems.remove(key);

		if (removedItem == null)
		{
			throw new IllegalArgumentException("Product not found in cart: " + productId);
		}

		if (cartItems.isEmpty())
		{
			carts.remove(customerId);
		}
	}

	// Increases product quantity by one
	public void increaseQuantity(int customerId, String productId)
			throws ProductNotFoundException, InsufficientStockException
	{
		Map<String, CartItem> cartItems = carts.get(customerId);

		if (cartItems == null || cartItems.isEmpty())
		{
			throw new IllegalArgumentException("Cart is empty.");
		}

		if (productId == null || productId.trim().isEmpty())
		{
			throw new IllegalArgumentException("Product ID cannot be empty.");
		}

		String key = normalizeProductId(productId);

		CartItem cartItem = cartItems.get(key);

		if (cartItem == null)
		{
			throw new IllegalArgumentException("Product not found in cart: " + productId);
		}

		Product product = productService.searchProductById(productId.trim());

		if (cartItem.getQuantity() >= product.getQuantity())
		{
			throw new InsufficientStockException("No more stock available for " + product.getProductName() + ".");
		}

		cartItem.setPrice(product.getPrice());

		cartItem.setQuantity(cartItem.getQuantity() + 1);
	}

	// Decreases product quantity by one
	public void decreaseQuantity(int customerId, String productId)
	{
		Map<String, CartItem> cartItems = carts.get(customerId);

		if (cartItems == null || cartItems.isEmpty())
		{
			throw new IllegalArgumentException("Cart is empty.");
		}

		if (productId == null || productId.trim().isEmpty())
		{
			throw new IllegalArgumentException("Product ID cannot be empty.");
		}

		String key = normalizeProductId(productId);

		CartItem cartItem = cartItems.get(key);

		if (cartItem == null)
		{
			throw new IllegalArgumentException("Product not found in cart: " + productId);
		}

		if (cartItem.getQuantity() == 1)
		{
			cartItems.remove(key);

			if (cartItems.isEmpty())
			{
				carts.remove(customerId);
			}
		}
		else
		{
			cartItem.setQuantity(cartItem.getQuantity() - 1);
		}
	}

	// Updates cart prices with current product prices
	private void synchronizeCartPrices(Map<String, CartItem> cartItems) throws ProductNotFoundException
	{
		for (CartItem item : cartItems.values())
		{
			Product product = productService.searchProductById(item.getProductId());

			item.setPrice(product.getPrice());
		}
	}

	// Returns all items in the customer's cart
	public List<CartItem> viewCart(int customerId) throws ProductNotFoundException
	{
		Map<String, CartItem> cartItems = carts.get(customerId);

		if (cartItems == null || cartItems.isEmpty())
		{
			return new ArrayList<>();
		}

		synchronizeCartPrices(cartItems);

		return new ArrayList<>(cartItems.values());
	}

	// Calculates the total cart amount
	public double calculateCartTotal(int customerId) throws ProductNotFoundException
	{
		Map<String, CartItem> cartItems = carts.get(customerId);

		if (cartItems == null || cartItems.isEmpty())
		{
			return 0;
		}

		synchronizeCartPrices(cartItems);

		double total = 0;

		for (CartItem item : cartItems.values())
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

	// Normalizes Product ID for consistent lookup
	private String normalizeProductId(String productId)
	{
		return productId.trim().toUpperCase(Locale.ROOT);
	}
}
