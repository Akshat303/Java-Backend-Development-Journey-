package com.cf;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Driver3
{

	public static void main(String[] args)
	{

		CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<String>();

		list.add("BLR");
		list.add("DL");
		list.add("AHM");
		list.add("JP");

		Iterator<String> itr = list.iterator();

		while (itr.hasNext()) // 4 times
		{
			String element = itr.next();
			System.out.println(element);
			list.add("mumbai");
		}
		System.out.println(list);
	}
}