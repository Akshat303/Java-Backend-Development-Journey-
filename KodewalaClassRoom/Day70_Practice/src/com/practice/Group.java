package com.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Group
{

	public static void main(String[] args)
	{

		List<String> input = Arrays.asList(
				"Hyderabad", "Mumbai", "Bangalore", "Chennai", "Mysore", "Goa", "Ahmedabad", "Raipur", "Jaipur", "GGN"
		);

		Map<Object, List<String>> output = input.stream()
												.collect(Collectors.groupingBy(w -> w.length()));

		System.out.println(output);
	}
}