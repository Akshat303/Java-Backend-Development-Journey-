package com.collectionHashset;

import java.util.HashSet;

public class Driver
{

	public static void main(String[] args)
	{

		String name1 = "Akshat";
		String name2 = "Akshat";
//		System.out.println(name1.equals(name2));

		Customer c1 = new Customer("Akshat", "Sri", "ak@gmail.com",121);
		Customer c2 = new Customer("Ravi", "Kr", "rk@gmail.com",123);
		Customer c3 = new Customer("Annu", "ch", "an@gmail.com",124);
		Customer c4 = new Customer("Annu", "ch", "an@gmail.com",124);

		System.out.println(c3.equals(c4));
		System.out.print("Hashcode --> ");
		System.out.println(c3.hashCode() == c4.hashCode());
		// Store Customers
		HashSet<Customer> customers = new HashSet<Customer>();
		customers.add(c1);
		customers.add(c2);
		customers.add(c3);
		customers.add(c4);

		System.out.println("Size " + customers.size());
	}

}
