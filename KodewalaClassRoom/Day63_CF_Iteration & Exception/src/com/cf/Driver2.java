package com.cf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver2
{

	public static void main(String[] args)
	{

		List<String> list = new ArrayList<String>();

		list.add("Delhi");
		list.add("Bangalore");
		list.add("Gurugram");
		list.add("Ahmedabad"); // excepted modCount --> 4

		Iterator<String> itr = list.iterator();

		while (itr.hasNext())
		{
			String element = itr.next();

			// remove the element at index 2nd , modCount --> 5
			// add and remove element always modCount is change and give exception

			list.remove(2);

			list.add("Kanpur");

			itr.remove(); // IndexOutOfBoundsException

			list.set(1, "Dh"); // not give exception b/c set is not change modCount

			System.out.println(element);
		}
	}
}