package com.linkedlist1;

import java.util.LinkedList;

public class Driver2
{

	public final void m1()
	{

	}

	public final void m1(String s)
	{

	}

	public static void main(String[] args)
	{
		// Creating linkedlist which can store an elements.
		LinkedList<String> list = new LinkedList<String>();

		// Storing elements
		list.add("BLR");
		list.add("CH");
		list.add("HYD");
		list.add("MYSORE");
		list.add("DL");
		list.add("CG");
		list.add("AHM");
		list.add(3, "DELHI");
		list.add("AHM");
		System.out.println(list);
	}

}