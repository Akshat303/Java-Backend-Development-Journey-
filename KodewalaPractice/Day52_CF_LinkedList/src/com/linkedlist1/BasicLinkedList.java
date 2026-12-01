package com.linkedlist1;

import java.util.LinkedList;

public class BasicLinkedList
{

	public static void main(String[] args)
	{
		LinkedList<String> stName = new LinkedList<String>();
		stName.add("Akshat");
		stName.add("Annu");
		stName.add("Amit");
		stName.add("Abhi");
		stName.add("Rohit");

		System.out.println(stName);
		stName.add(null);

		// Index 2 par
		stName.add(2, "Neha");
		System.out.println(stName);

		stName.addFirst("First");
		stName.addLast("Last");
		System.out.println(stName);

		for (String name : stName)
		{
			System.out.println(name);
		}

	}

}
