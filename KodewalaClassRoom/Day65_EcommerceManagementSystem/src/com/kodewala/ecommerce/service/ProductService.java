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

	// Initializes ProductRepository
	public ProductService(ProductRepository productRepository)
		{
			this.productRepository = productRepository;
		}

	// Adds a new product
	public void addProduct(Product product) throws InvalidQuantityException
	{

		if (product.getPrice() <= 0)
		{
			throw new IllegalArgumentException("Product price must be greater than zero.");
		}

		if (product.getQuantity() <= 0)
		{
			throw new InvalidQuantityException("Product quantity must be greater than zero.");
		}

		if (product.getProductName() == null || product.getProductName().trim().isEmpty())
		{
			throw new IllegalArgumentException("Product name cannot be empty.");
		}

		if (product.getCategory() == null || product.getCategory().trim().isEmpty())
		{
			throw new IllegalArgumentException("Product category cannot be empty.");
		}

		if (product.getBrand() == null || product.getBrand().trim().isEmpty())
		{
			throw new IllegalArgumentException("Product brand cannot be empty.");
		}

		if (productRepository.findById(product.getProductId()) != null)
		{
			throw new IllegalArgumentException("Product ID already exists.");
		}

		productRepository.addProduct(product);
	}

	// Returns all products
	public List<Product> getAllProducts()
	{
		return productRepository.getAllProducts();
	}

	// Searches product by ID
	public Product searchProductById(int productId) throws ProductNotFoundException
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

		for (Product product : productRepository.getAllProducts())
		{

			if (product.getProductName().equalsIgnoreCase(productName))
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

		for (Product product : productRepository.getAllProducts())
		{

			if (product.getCategory().equalsIgnoreCase(category))
			{
				matchedProducts.add(product);
			}
		}

		return matchedProducts;
	}

	// Updates product price
	public void updateProductPrice(int productId, double newPrice) throws ProductNotFoundException
	{

		if (newPrice <= 0)
		{
			throw new IllegalArgumentException("Product price must be greater than zero.");
		}

		Product product = searchProductById(productId);
		product.setPrice(newPrice);
	}

	// Updates product quantity
	public void updateProductQuantity(int productId, int newQuantity)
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
	public void deleteProduct(int productId) throws ProductNotFoundException
	{

		Product product = searchProductById(productId);
		productRepository.deleteProduct(product.getProductId());
	}
}
