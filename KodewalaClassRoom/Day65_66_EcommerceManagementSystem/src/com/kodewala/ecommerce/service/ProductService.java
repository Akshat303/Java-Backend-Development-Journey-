package com.kodewala.ecommerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import com.kodewala.ecommerce.exception.InvalidQuantityException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.ProductRepository;

public class ProductService
{
	// Repository reference
	private final ProductRepository productRepository;

	// Generates unique product IDs
	private int nextProductId = 101;

	// Initializes ProductRepository
	public ProductService(ProductRepository productRepository)
		{
			if (productRepository == null)
			{
				throw new IllegalArgumentException("ProductRepository cannot be null.");
			}

			this.productRepository = productRepository;
		}

	// Generates product ID using product name
	private String generateProductId(String productName)
	{
		String cleanName = productName.trim().replaceAll("\\s+", "");

		String prefix = cleanName.substring(0, Math.min(3, cleanName.length())).toUpperCase(Locale.ROOT);

		return prefix + nextProductId;
	}

	// Checks whether the product already exists
	public boolean isDuplicateProduct(String productName, String brand, String category)
	{
		if (productName == null || productName.trim().isEmpty() || brand == null || brand.trim().isEmpty()
				|| category == null || category.trim().isEmpty())
		{
			return false;
		}

		return productRepository.isDuplicateProduct(productName.trim(), brand.trim(), category.trim());
	}

	// Adds a new product
	public Product addProduct(String productName, String category, double price, int quantity, String brand)
			throws InvalidQuantityException
	{
		if (productName == null || productName.trim().isEmpty())
		{
			throw new IllegalArgumentException("Product name cannot be empty.");
		}

		if (category == null || category.trim().isEmpty())
		{
			throw new IllegalArgumentException("Product category cannot be empty.");
		}

		if (brand == null || brand.trim().isEmpty())
		{
			throw new IllegalArgumentException("Product brand cannot be empty.");
		}

		if (Double.isNaN(price) || Double.isInfinite(price) || price <= 0)
		{
			throw new IllegalArgumentException("Product price must be a valid number greater than zero.");
		}

		if (quantity <= 0)
		{
			throw new InvalidQuantityException("Product quantity must be greater than zero.");
		}

		String cleanName = productName.trim();
		String cleanCategory = category.trim();
		String cleanBrand = brand.trim();

		// Checks duplicate product
		if (isDuplicateProduct(cleanName, cleanBrand, cleanCategory))
		{
			throw new IllegalArgumentException("This product already exists.");
		}

		// Generates unique product ID
		String productId = generateProductId(cleanName);

		Product product = new Product(productId, cleanName, cleanCategory, price, quantity, cleanBrand);

		// Saves product in repository
		productRepository.addProduct(product);

		// Increments ID only after successful product creation
		nextProductId++;

		return product;
	}

	// Returns all products
	public List<Product> getAllProducts()
	{
		return productRepository.getAllProducts();
	}

	// Searches product by ID
	public Product searchProductById(String productId) throws ProductNotFoundException
	{
		if (productId == null || productId.trim().isEmpty())
		{
			throw new ProductNotFoundException("Product ID cannot be empty.");
		}

		Product product = productRepository.findById(productId.trim());

		if (product == null)
		{
			throw new ProductNotFoundException("Product not found with ID: " + productId);
		}

		return product;
	}

	// Searches products using partial or complete name
	public List<Product> searchProductByName(String productName)
	{
		if (productName == null || productName.trim().isEmpty())
		{
			return new ArrayList<>();
		}

		return productRepository.findByName(productName.trim());
	}

	// Searches products by exact category
	public List<Product> searchProductByCategory(String category)
	{
		if (category == null || category.trim().isEmpty())
		{
			return new ArrayList<>();
		}

		return productRepository.findByCategory(category.trim());
	}

	// Updates product price
	public void updateProductPrice(String productId, double newPrice) throws ProductNotFoundException
	{
		if (Double.isNaN(newPrice) || Double.isInfinite(newPrice) || newPrice <= 0)
		{
			throw new IllegalArgumentException("Product price must be a valid number greater than zero.");
		}

		Product product = searchProductById(productId);

		product.setPrice(newPrice);
	}

	// Updates product quantity
	public void updateProductQuantity(String productId, int newQuantity)
			throws ProductNotFoundException, InvalidQuantityException
	{
		if (newQuantity < 0)
		{
			throw new InvalidQuantityException("Product quantity cannot be negative.");
		}

		Product product = searchProductById(productId);

		product.setQuantity(newQuantity);
	}

	// Deletes a product
	public void deleteProduct(String productId) throws ProductNotFoundException
	{
		Product product = searchProductById(productId);

		productRepository.deleteProduct(product.getProductId());
	}
}
