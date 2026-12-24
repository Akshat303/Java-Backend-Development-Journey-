package com.kd.streamapi;

import java.util.Arrays;
import java.util.List;

public class Driver2
{
	public static void main(String[] args)
	{
		List<String> input = Arrays.asList("Mum", "Blr", "Mum", "Dl", "Dh", "Rnc", "Dl");

		System.out.println("Total elements - " + input.stream().count());

		// Remove the duplicate
		System.out.println("Remove the duplicate");
		input.stream().distinct().forEach(w -> System.out.println(w));

		// Take only first 3 elements
		System.out.println("Take only first 3 elements");
		input.stream().limit(3).forEach(l -> System.out.println(l));

		// Do not take first Nelement : N = 2
		System.out.println("Do not take first Nelement : N = 2");
		input.stream().skip(2).forEach(l -> System.out.println(l));

		// Sort the elements
		System.out.println("Sort the elements");
		input.stream().sorted().forEach(sh -> System.out.println(sh));

		// sort by length
		System.out.println("sort by length -->  Ascending");
		input.stream().sorted((a, b) -> a.length() - b.length()).forEach(sl -> System.out.println(sl));

		System.out.println("sort by length --> Descending");
		input.stream().sorted((a, b) -> b.length() - a.length()).forEach(sl -> System.out.println(sl));
	}
}
