package com.treeSet1;

import java.util.Set;
import java.util.TreeSet;

public class Driver
{

	public static void main(String[] args)
	{
		Set<String> set = new TreeSet<String>();
		set.add("Blr");
		set.add("Blr");
		set.add("Mum");
		set.add("Dhn");
		set.add("Rnc");
		set.add("Dhn");

		System.out.println(set);

		System.out.println("Blr".compareTo("Dhn"));
		System.out.println("Dhn".compareTo("Blr"));
		System.out.println("Blr".compareTo("Blr")); // Skip
	}

}
