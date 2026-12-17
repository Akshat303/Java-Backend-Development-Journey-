package com.cf;

import java.util.ArrayList;

public class Driver4
{

	public static void main(String[] args)
	{
		ArrayList<String> list = new ArrayList<String>();
		list.add("Blr");
		list.add("Dl");
		list.add("Dh");
		list.add("Rnc");
		for (int i = 0; i < list.size(); i++)
		{
			list.add("Hello");
		}
		System.out.println(list);

	}

}
