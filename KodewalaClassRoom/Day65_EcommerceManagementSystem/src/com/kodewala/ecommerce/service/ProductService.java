package com.kodewala.ecommerce.service;

import java.util.ArrayList;
import java.util.List;

import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.exception.InvalidQuantityException;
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
			this.productRepository = productRepository;
		}

	// Generates product ID using product name
	private String generateProductId(String productName)
	{
		String cleanName = productName.trim().replaceAll("\\s+", "");

		String prefix = cleanName.substring(0, Math.min(3, cleanName.length())).toUpperCase();

		return prefix + nextProductId++;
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

		if (price <= 0)
		{
			throw new IllegalArgumentException("Product price must be greater than zero.");
		}

		if (quantity <= 0)
		{
			throw new InvalidQuantityException("Product quantity must be greater than zero.");
		}

		// Checks duplicate product
		// Same Name + Brand + Category → Duplicate error.
		// Same Name + Different Brand → Allowed.
		// Different Name + Same Brand → Allowed.

		if (productRepository.findByNameAndBrandAndCategory(productName, brand, category) != null)
		{
			throw new IllegalArgumentException("This product already exists.");
		}

		// Generates unique product ID
		String productId = generateProductId(productName);

		Product product = new Product(productId, productName, category, price, quantity, brand);

		productRepository.addProduct(product);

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
		Product product = productRepository.findById(productId);

		if (product == null)
		{
			throw new ProductNotFoundException("Product not found with ID: " + productId);
		}

		return product;
	}

	// Searches products by name
	public List<Product> searchProductByName(String productName)
	{
		List<Product> matchedProducts = new ArrayList<>();

		if (productName == null || productName.trim().isEmpty())
		{
			return matchedProducts;
		}

		for (Product product : productRepository.getAllProducts())
		{
			if (product.getProductName().toLowerCase().contains(productName.trim().toLowerCase()))
			{
				matchedProducts.add(product);
			}
		}

		return matchedProducts;
	}

	// Searches products by category
	public List<Product> searchProductByCategory(String category)
	{
		List<Product> matchedProducts = new ArrayList<>();

		if (category == null || category.trim().isEmpty())
		{
			return matchedProducts;
		}

		for (Product product : productRepository.getAllProducts())
		{
			if (product.getCategory().equalsIgnoreCase(category.trim()))
			{
				matchedProducts.add(product);
			}
		}

		return matchedProducts;
	}

	// Updates product price
	public void updateProductPrice(String productId, double newPrice) throws ProductNotFoundException
	{
		if (newPrice <= 0)
		{
			throw new IllegalArgumentException("Product price must be greater than zero.");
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