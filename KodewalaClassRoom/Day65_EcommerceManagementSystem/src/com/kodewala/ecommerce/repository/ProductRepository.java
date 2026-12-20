package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.List;

import com.kodewala.ecommerce.model.Product;

public class ProductRepository
{

	// Stores all products in memory
	private final List<Product> products = new ArrayList<>();

	// Adds a new product
	public void addProduct(Product product)
	{
		products.add(product);
	}

	// Returns all products
	public List<Product> getAllProducts()
	{
		return new ArrayList<>(products);
	}

	// Finds a product by ID
	public Product findById(String productId)
	{

		for (Product product : products)
		{

			if (product.getProductId().equalsIgnoreCase(productId.trim()))
			{
				return product;
			}
		}

		return null;
	}

	// Deletes a product by ID
	public boolean deleteProduct(String productId)
	{

		Product product = findById(productId);

		if (product != null)
		{
			products.remove(product);
			return true;
		}

		return false;
	}

	// Finds product by name, brand and category
	// --> Duplicate product check
	// Same Name + Brand + Category → Duplicate error.
	// Same Name + Different Brand → Allowed.
	// Different Name + Same Brand → Allowed.
	public Product findByNameAndBrandAndCategory(String productName, String brand, String category)
	{

		for (Product product : products)
		{

			if (product.getProductName().equalsIgnoreCase(productName.trim())
					&& product.getBrand().equalsIgnoreCase(brand.trim())
					&& product.getCategory().equalsIgnoreCase(category.trim()))
			{

				return product;
			}
		}

		return null;
	}
}
