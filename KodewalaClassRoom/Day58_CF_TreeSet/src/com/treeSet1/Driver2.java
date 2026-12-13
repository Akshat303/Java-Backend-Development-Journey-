package com.treeSet1;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

// sorting(tree) + uniqueness(set) --> treeset
public class Driver2
{

	public static void main(String[] args)
	{

		Product p1 = new Product("iphone17", "Mobile");
		Product p2 = new Product("iphone16", "Mobile");
		Product p3 = new Product("Ac", "Electronic");
		Product p4 = new Product("Copy", "stationery");
		Product p5 = new Product("Copy", "stationery");
		Product p6 = new Product("iphone17", "AMobile");

		Set<Product> product = new TreeSet<Product>();

		product.add(p1);
		product.add(p2);
		product.add(p3);
		product.add(p4);
		product.add(p5);
		product.add(p6);

		System.out.println(product);
		System.out.println(product.size());

		for (Product p : product)
		{
			System.out.println("Name -> " + p.productName + " Type -> " + p.productType);
		}

	}

}
