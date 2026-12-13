package com.treeSet1;

public class Product implements Comparable<Product>
{

	String productName;
	String productType;

	public Product(String productName, String productType)
		{
			super();
			this.productName = productName;
			this.productType = productType;
		}

	@Override
	public int compareTo(Product p)
	{
		// System.out.println(" comparing(new) : " + this.productName + " ,
		// against(existing) : " + p.productName);
		// System.out .println(" result is : " +
		// this.productName.compareTo(p.productName));

		int result = this.productName.compareTo(p.productName);
		if (result == 0)
		{
			return this.productType.compareTo(p.productType);
		}

		return this.productName.compareTo(p.productName);

		// return this.productName.compareTo(p.productName) +
		// this.productType.compareTo(p.productType);
	}

}
