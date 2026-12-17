package com.cf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Driver
{

	public static void main(String[] args)
	{

		// 1st
		List<String> list = new ArrayList<String>();
		list.add("Delhi");
		list.add("Bangalore");

		// 2nd
		List<String> list1 = Arrays.asList("BLR", "DL", "AHM"); // 3 elements fix capacity

		// trying to modify it
		list1.set(2, "Mysore");

		System.out.println(list1);

		List<String> unmodifiableList = Collections.unmodifiableList(list); // Read only
		unmodifiableList.set(0, "Something");

	}
}
