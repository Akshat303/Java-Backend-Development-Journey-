package com.kd.streamapi;

import java.util.Arrays;
import java.util.List;

public class Driver3
{

	public static void main(String[] args)
	{

		List<Integer> salary = Arrays.asList(1000, 1300, 900, 222, 2000, 2334, 1000, 9900);

		salary.stream().distinct().sorted((a, b) -> b - a).forEach(s -> System.out.println(s));

		System.out.println("Find 2nd highest");
		salary.stream().distinct().sorted((a, b) -> b - a).skip(1).limit(1).forEach(l -> System.out.println(l));
	}

}
