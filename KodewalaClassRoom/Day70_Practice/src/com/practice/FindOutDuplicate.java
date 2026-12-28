package com.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindOutDuplicate
{

	public static void main(String[] args)
	{
		List<String> cities = Arrays.asList("Delhi", "Mumbai", "Pune", "Delhi", "Bangalore", "Mumbai", "Pune");

		Set<String> set = new HashSet<>();

		// for (String city : cities)
		// {
		// boolean isAdded = set.add(city);
		//
		// if (isAdded == false)
		// {
		// System.out.println(city);
		// }
		// }

		cities	.stream()
				.filter(city -> !set.add(city))
				.forEach(System.out::println);

		System.out.println("Sort by Length");
		cities	.stream()
				.filter(city -> !set.add(city))
				.distinct()
				.sorted(Comparator.comparingInt(String::length))
				.forEach(System.out::println);
	}

}
