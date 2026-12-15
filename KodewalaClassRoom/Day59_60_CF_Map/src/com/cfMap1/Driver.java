package com.cfMap1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Driver
{

	public static void main(String[] args)
	{

		Set<String> set = new HashSet<String>();
		set.add("xyz");
		System.out.println(set);

		// Store key and value

		Map<String, String> map = new HashMap<String, String>();// default cap --> 16

		map.put("Ka", "Blr");
		map.put("MH", "Mumbai");
		map.put("DL", "New Delhi");
		map.put("TN", "Chennai");
		map.put("TS", "Hyderabad");
		map.put("WB", "Kolkata");
		// map.put("WB", "Kolkata2");
		map.put("PB", "CG");
		map.put("HR", "CG");

		System.out.println(map);
		System.out.println(map.size());

	}

}
