package com.linkedHashSet1;

import java.util.Set;
import java.util.TreeSet;

public class DriverSort
{

	public static void main(String[] args)
	{
		Set<String> set = new TreeSet<String>(); // TC--> O(Log n), TreeSet is use for sorting order & duplicate is not
													// allow , null is
													// give exception
													// , other than 0 give -ve --> first one is smaller, +ve --> first
													// one is large

		set.add("blr");
		set.add("dhn");
		set.add("dl");
		set.add("ahm");
		set.add("ggn");
		set.add("ch");
		set.add("ch");

		System.out.println(set);

	}

}
