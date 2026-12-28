package com.kd.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver
{

	public static void main(String[] args)
	{
		// Find out name Starting with 'b'

		List<List<String>> data = Arrays.asList(
				Arrays.asList("Bangalore", "Chennai", "Hyderabad", "Mumbai", "Pune"),
				Arrays.asList("Kolkata", "New Delhi", "Ahmedabad", "Jaipur", "Lucknow"),
				Arrays.asList("Bhopal", "Indore", "Kochi", "Coimbatore", "Mysore"),
				Arrays.asList("Visakhapatnam", "Nagpur", "Surat", "Chandigarh", "Thiruvananthapuram")
		);

		System.out.println("input " + data);

		// first convert 2d array/list to 1d --> dlatMap(2d) --> 1d
		System.out.println(data.stream().flatMap(list -> list.stream()).collect(Collectors.toList()));

		// Method 1: Using forEach()
		data.stream().flatMap(list -> list.stream()).filter(w -> w.startsWith("B")).forEach(System.out::println);

		// Method 2: Using collect()
		System.out.println(
				data.stream().flatMap(list -> list.stream()).filter(w -> w.startsWith("B")).collect(Collectors.toList())
		);
	}

	// 2d array --> flatMap -->1d array

	// Map operation is only apply 1d array

	// 3d FM --> 2d (FM) --> 1d

}
