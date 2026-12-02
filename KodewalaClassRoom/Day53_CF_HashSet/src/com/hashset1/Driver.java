package com.hashset1;

import java.util.HashSet;

public class Driver
{
	public static void main(String[] args)
	{

		String element = "Blr";

		int hash = element.hashCode();
		System.out.println(hash);

		int spreadHash = hash ^ (hash >>> 16);
		System.out.println(spreadHash);

		int index = spreadHash & 15;
		System.out.println(index);

		// Default capacity is 16 {index 0-15}

		HashSet<String> set = new HashSet<String>();

		set.add("Blr"); // store in 9th index
		set.add("Blr"); // no duplicate element allow
		set.add("Ch");
		set.add("Dhn");
		set.add("Dl");
		set.add("Ahm");
		set.add("Cg");
		set.add("Rnc");

		System.out.println(set);

	}
}
