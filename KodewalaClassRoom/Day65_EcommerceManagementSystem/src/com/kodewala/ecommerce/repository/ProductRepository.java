package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import com.kodewala.ecommerce.model.Product;

public class ProductRepository
{
	// Stores products using Product ID as key
	private final Map<String, Product> products = new HashMap<>();

	// Stores Product IDs by exact product name
	private final Map<String, Set<String>> productsByName = new HashMap<>();

	// Stores Product IDs by exact category
	private final Map<String, Set<String>> productsByCategory = new HashMap<>();

	// Stores unique product combinations
	private final Set<String> productKeys = new HashSet<>();

	// Adds a new product and updates all indexes
	public void addProduct(Product product)
	{
		if (product == null)
		{
			throw new IllegalArgumentException("Product cannot be null.");
		}

		String productId = normalize(product.getProductId());
		String productName = normalize(product.getProductName());
		String category = normalize(product.getCategory());
		String brand = normalize(product.getBrand());

		if (productId.isEmpty() || productName.isEmpty() || category.isEmpty() || brand.isEmpty())
		{
			throw new IllegalArgumentException("Product ID, name, category and brand cannot be empty.");
		}

		// Prevents duplicate Product ID
		if (products.containsKey(productId))
		{
			throw new IllegalArgumentException("Product ID already exists: " + product.getProductId());
		}

		String productKey = generateProductKey(productName, brand, category);

		// Prevents duplicate product combination
		if (productKeys.contains(productKey))
		{
			throw new IllegalArgumentException("This product already exists.");
		}

		// Stores product using Product ID
		products.put(productId, product);

		// Updates name index
		productsByName.computeIfAbsent(productName, key -> new HashSet<>()).add(productId);

		// Updates category index
		productsByCategory.computeIfAbsent(category, key -> new HashSet<>()).add(productId);

		// Stores unique product combination
		productKeys.add(productKey);
	}

	// Returns all products
	public List<Product> getAllProducts()
	{
		return new ArrayList<>(products.values());
	}

	// Finds product by ID
	public Product findById(String productId)
	{
		if (productId == null || productId.trim().isEmpty())
		{
			return null;
		}

		return products.get(normalize(productId));
	}

	// Finds products by partial or complete name
	public List<Product> findByName(String productName)
	{
		List<Product> matchedProducts = new ArrayList<>();

		if (productName == null || productName.trim().isEmpty())
		{
			return matchedProducts;
		}

		String searchKey = normalize(productName);

		// Uses name index for exact match
		Set<String> exactMatches = productsByName.get(searchKey);

		if (exactMatches != null)
		{
			return getProductsByIds(exactMatches);
		}

		// Uses iteration for partial match
		for (Product product : products.values())
		{
			String existingName = normalize(product.getProductName());

			if (existingName.contains(searchKey))
			{
				matchedProducts.add(product);
			}
		}

		return matchedProducts;
	}

	// Finds products by exact category
	public List<Product> findByCategory(String category)
	{
		if (category == null || category.trim().isEmpty())
		{
			return new ArrayList<>();
		}

		String key = normalize(category);
		Set<String> productIds = productsByCategory.get(key);

		return getProductsByIds(productIds);
	}

	// Checks whether a duplicate product exists
	public boolean isDuplicateProduct(String productName, String brand, String category)
	{
		if (productName == null || brand == null || category == null)
		{
			return false;
		}

		if (productName.trim().isEmpty() || brand.trim().isEmpty() || category.trim().isEmpty())
		{
			return false;
		}

		String productKey = generateProductKey(normalize(productName), normalize(brand), normalize(category));

		return productKeys.contains(productKey);
	}

	// Deletes a product and updates all indexes
	public boolean deleteProduct(String productId)
	{
		if (productId == null || productId.trim().isEmpty())
		{
			return false;
		}

		String key = normalize(productId);

		Product product = products.remove(key);

		if (product == null)
		{
			return false;
		}

		String productName = normalize(product.getProductName());
		String category = normalize(product.getCategory());
		String brand = normalize(product.getBrand());

		// Removes Product ID from name index
		removeFromIndex(productsByName, productName, key);

		// Removes Product ID from category index
		removeFromIndex(productsByCategory, category, key);

		// Removes duplicate checking key
		productKeys.remove(generateProductKey(productName, brand, category));

		return true;
	}

	// Returns products using their IDs
	private List<Product> getProductsByIds(Set<String> productIds)
	{
		List<Product> matchedProducts = new ArrayList<>();

		if (productIds == null)
		{
			return matchedProducts;
		}

		for (String productId : productIds)
		{
			Product product = products.get(productId);

			if (product != null)
			{
				matchedProducts.add(product);
			}
		}

		return matchedProducts;
	}

	// Removes Product ID from an index
	private void removeFromIndex(Map<String, Set<String>> index, String indexKey, String productId)
	{
		Set<String> productIds = index.get(indexKey);

		if (productIds != null)
		{
			productIds.remove(productId);

			if (productIds.isEmpty())
			{
				index.remove(indexKey);
			}
		}
	}

	// Generates a collision-safe unique product key
	private String generateProductKey(String productName, String brand, String category)
	{
		return productName.length() + ":" + productName + brand.length() + ":" + brand + category.length() + ":"
				+ category;
	}

	// Normalizes text for case-insensitive operations
	private String normalize(String value)
	{
		if (value == null)
		{
			return "";
		}

		return value.trim().toLowerCase(Locale.ROOT);
	}
}
