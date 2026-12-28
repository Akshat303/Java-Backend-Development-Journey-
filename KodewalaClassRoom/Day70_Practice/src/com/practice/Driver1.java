package com.practice;

import java.util.Map;
import java.util.stream.Collectors;

public class Driver1
{

	public static void main(String[] args)
	{

		String str = "Apple"; // perform some operation --> toChar array

		// str.chars().forEach(a -> System.out.println(a));

		// str.chars().mapToObj(c -> (char) c);

		Map<Object, Long> output = str	.chars()
										.mapToObj(c -> (char) c)
										.collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		System.out.println(output);
	}

}