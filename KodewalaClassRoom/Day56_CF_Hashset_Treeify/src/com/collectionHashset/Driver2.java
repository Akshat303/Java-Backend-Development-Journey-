package com.collectionHashset;

import java.util.HashSet;

public class Driver2
{

	public static void main(String[] args)
	{

		Customer2 c1 = new Customer2("Akshat", "Sri", "ak@gmail.com", 121);
		Customer2 c2 = new Customer2("Ravi", "Kr", "rk@gmail.com", 123);
		Customer2 c3 = new Customer2("Annu", "ch", "an@gmail.com", 124);
		Customer2 c4 = new Customer2("Annu", "ch", "an@gmail.com", 124);
		Customer2 c5 = new Customer2("Aksha", "Sri", "ak@gmail.com", 121);
		Customer2 c6 = new Customer2("Rav", "Kr", "rk@gmail.com", 123);
		Customer2 c7 = new Customer2("Ann", "ch", "an@gmail.com", 124);
		Customer2 c8 = new Customer2("An", "ch", "an@gmail.com", 124);
		Customer2 c9 = new Customer2("Ann", "ch", "an@gmail.com", 124);
		Customer2 c10 = new Customer2("An", "ch", "an@gmail.com", 124);

		System.out.println(c3.equals(c4));
		System.out.print("Hashcode --> ");
		System.out.println(c3.hashCode() == c4.hashCode());

		// Store Customer2s
		HashSet<Customer2> customer2s = new HashSet<Customer2>(64);

		customer2s.add(c1);
		customer2s.add(c2);
		customer2s.add(c3);
		customer2s.add(c4);
		customer2s.add(c5);
		customer2s.add(c6);
		customer2s.add(c7);
		customer2s.add(c8);
		customer2s.add(c9); // size is min 65 and after the 8 collision at the same index convert to balance
							// tree --> treeify TC --> O(Log n)
		customer2s.add(c10);

		customer2s.remove(c5); // < 6 untreeify tree to linked list
		customer2s.remove(c6);
		customer2s.remove(c7);
		customer2s.remove(c8);
		customer2s.remove(c9);

		System.out.println("Size " + customer2s.size());
	}

}
