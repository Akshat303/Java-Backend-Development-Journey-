package com.hashset1;

import java.util.HashSet;
import java.util.Set;

public class SameIndex
{

	public static void main(String[] args)
	{

		String s1 = "FB";
		String s2 = "Ea";

		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());

		System.out.println(s1.equals(s2));

		Set<String> test = new HashSet<String>(8);

		test.add("FB");
		test.add("Ea");
		test.add("Ak");
		System.out.println(test);
	}
}
