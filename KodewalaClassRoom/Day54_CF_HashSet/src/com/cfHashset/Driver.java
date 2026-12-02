package com.cfHashset;

import java.util.HashSet;
import java.util.Set;

public class Driver
{

	public static void main(String[] args)
	{
		Set<String> city = new HashSet<String>(2);
		city.add("BLR"); // set.get("BLR") --> set.contain("BLR")
		city.add("DL");
		city.add("MUM");
		city.add("HYD");
		city.add("DHN");
		city.add(null);

		System.out.println(city);

		System.out.println(city.contains("BLR"));
	}

}
