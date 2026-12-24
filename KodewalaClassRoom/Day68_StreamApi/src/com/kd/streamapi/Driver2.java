package com.kd.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver2
{

	public static void main(String[] args)
	{

		// Task: find out even numbers from given list of integers and then multiply by
		// 5.
		// Also you can count the number as well(total) / print

		List<Integer> input = Arrays.asList(2, 3, 4, 6, 8, 4, 1, 6, 4, 3);

		Stream<Integer> stream = input.stream(); // stream

		List<Integer> output = stream.filter(n -> n % 2 == 0).map(n -> n * 5).collect(Collectors.toList());

		System.out.println(output);

		Stream<Integer> stream1 = input.stream();

		stream1.filter(n -> n % 2 == 0).map(n -> n * 5).forEach(n -> System.out.println(n));

		// System.out.println(output);

		long total = stream.filter(n -> n % 2 == 0).map(n -> n * 5).count();
		System.out.println(total);
	}
}