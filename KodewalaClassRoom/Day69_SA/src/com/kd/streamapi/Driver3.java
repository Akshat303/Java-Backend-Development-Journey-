package com.kd.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Driver3
{

	public static void main(String[] args)
	{

		List<Integer> salary = Arrays.asList(1000, 1300, 900, 222, 2000, 2334, 1000, 9900);
		
		// Print Salary
		salary.stream()
		.distinct()
		.sorted((a, b) -> b - a)
		.forEach(h -> System.out.println(h));

		/*
		 * Stream<Integer> sortNo = salary.stream().distinct().sorted((a, b) -> b - a);
		 * 
		 * sortNo.forEach(s -> System.out.println(s)); // forEach() ek terminal
		 * operation hai. // Stream is consume
		 * 
		 * System.out.println("Find 2nd highest");
		 * 
		 * // Stream has already been operated upon or closed
		 * 
		 * Stream<Integer> sN = sortNo.skip(1).limit(1); sN.forEach(l ->
		 * System.out.println(l)); // exception b/c Stream is consume
		 */

		System.out.println("Find 2nd highest");
		salary.stream().distinct().sorted((a, b) -> b - a).skip(1).limit(1).forEach(l -> System.out.println(l));

		// Use Comparator.reverseOrder() instead of (a, b) -> b - a to avoid integer
		// overflow during subtraction.

		// Comparator.naturalOrder() -->Ascending Order
		// Comparator.reverseOrder() --> Descending Order

		System.out.println("Comparator.reverseOrder()");
		salary.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).limit(1).forEach(System.out::println);

		/*
		 * sorted() Natural order sorted(Comparator.naturalOrder()) Natural order
		 * sorted(Comparator.reverseOrder()) Reverse natural order
		 * 
		 */
	}

}
