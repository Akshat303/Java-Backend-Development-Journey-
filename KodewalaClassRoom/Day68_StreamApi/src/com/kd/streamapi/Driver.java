package com.kd.streamapi;

import java.util.Arrays;
import java.util.List;

public class Driver
{

	public static void main(String[] args)
	{

		// Task : find out even numbers from given list of integers and then multiply by
		// 5.
		// Also you can count the number as well(total) / print

		List<Integer> input = Arrays.asList(2, 3, 4, 6, 8, 4, 1, 6, 4, 3);

		// List<Integer> output = input.stream().filter(n -> n%2==0).map(n ->
		// n*5).collect(Collectors.toList());

		// input.stream().filter(n -> n % 2 == 0).map(n -> n * 5).forEach(n ->
		// System.out.println(n));

		// System.out.println(output);

		long total = input.stream().filter(n -> n % 2 == 0).map(n -> n * 5).count();
		System.out.println(total);
	}
}