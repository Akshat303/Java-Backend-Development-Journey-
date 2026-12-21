
package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.kodewala.ecommerce.model.Product;

public class ProductRepository
{

	// Stores products using Product ID as key
	private final Map<String, Product> products = new HashMap<>();

	// Stores products by exact product name
	private final Map<String, List<Product>> productsByName = new HashMap<>();

	// Stores products by exact category
	private final Map<String, List<Product>> productsByCategory = new HashMap<>();

	// Stores unique product combinations
	private final Set<String> productKeys = new HashSet<>();

	// Adds a new product and updates all indexes
	public void addProduct(Product product)
	{

		String productId = normalize(product.getProductId());
		String productName = normalize(product.getProductName());
		String category = normalize(product.getCategory());

		products.put(productId, product);

		productsByName.computeIfAbsent(productName, key -> new ArrayList<>()).add(product);

		productsByCategory.computeIfAbsent(category, key -> new ArrayList<>()).add(product);

		productKeys.add(generateProductKey(product.getProductName(), product.getBrand(), product.getCategory()));
	}

	// Returns all products
	public List<Product> getAllProducts()
	{
		return new ArrayList<>(products.values());
	}

	// Finds a product by ID
	public Product findById(String productId)
	{

		if (productId == null)
		{
			return null;
		}

		return products.get(normalize(productId));
	}

	// Finds products by exact name
	public List<Product> findByName(String productName)
	{

		if (productName == null)
		{
			return new ArrayList<>();
		}

		List<Product> matchedProducts = productsByName.get(normalize(productName));

		if (matchedProducts == null)
		{
			return new ArrayList<>();
		}

		return new ArrayList<>(matchedProducts);
	}

	// Finds products by exact category
	public List<Product> findByCategory(String category)
	{

		if (category == null)
		{
			return new ArrayList<>();
		}

		List<Product> matchedProducts = productsByCategory.get(normalize(category));

		if (matchedProducts == null)
		{
			return new ArrayList<>();
		}

		return new ArrayList<>(matchedProducts);
	}

	// Checks whether a duplicate product exists
	public boolean isDuplicateProduct(String productName, String brand, String category)
	{

		String productKey = generateProductKey(productName, brand, category);

		return productKeys.contains(productKey);
	}

	// Deletes a product and updates all indexes
	public boolean deleteProduct(String productId)
	{

		if (productId == null)
		{
			return false;
		}

		Product product = products.remove(normalize(productId));

		if (product == null)
		{
			return false;
		}

		String productName = normalize(product.getProductName());
		String category = normalize(product.getCategory());

		removeFromIndex(productsByName, productName, product);
		removeFromIndex(productsByCategory, category, product);

		productKeys.remove(generateProductKey(product.getProductName(), product.getBrand(), product.getCategory()));

		return true;
	}

	// Removes product from an index
	private void removeFromIndex(Map<String, List<Product>> index, String key, Product product)
	{

		List<Product> productList = index.get(key);

		if (productList != null)
		{
			productList.remove(product);

			if (productList.isEmpty())
			{
				index.remove(key);
			}
		}
	}

	// Generates a unique key for duplicate checking
	private String generateProductKey(String productName, String brand, String category)
	{

		return normalize(productName) + "|" + normalize(brand) + "|" + normalize(category);
	}

	// Normalizes text for case-insensitive searching
	private String normalize(String value)
	{
		return value.trim().toLowerCase();
	}
}
