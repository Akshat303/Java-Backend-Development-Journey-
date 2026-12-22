package com.kd.cf;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver1
{

	public static void main(String[] args)
	{

		// Storage
		List<String> list = new ArrayList<String>();

		list.add("Dhn");
		list.add("Blr");
		list.add("Dl");
		list.add("Mum");
		list.add("Hyd");

		// processing --> business logic
		for (String city : list)
		{
			if (city.startsWith("B"))
			{
				System.out.println(city);
			}
		}

		// java 8 onward --> Stream Api
		// List<String> result = list.stream().filter(city ->
		// city.startsWith("D")).collect(Collectors.toList());
		// System.out.println(result);

		Stream<String> stream = list.stream(); // converting collection to stream

		// Transformed all the element to lower case
		Stream<String> transformedStream = stream.map(city -> city.toLowerCase()); // this is stream object not collection

		// Find the city start with 'h'
		Stream<String> filterStream = transformedStream.filter(c -> c.startsWith("h"));

		List<String> result = filterStream.collect(Collectors.toList());

		// filter(city -> city.startsWith("D")).collect(Collectors.toList())
		System.out.println(result);
	}

}
