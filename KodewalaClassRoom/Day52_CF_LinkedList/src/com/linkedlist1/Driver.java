package com.linkedlist1;

import java.util.ArrayList;

public class Driver
{

	public static void main(String[] args)
	{
		// creating a container(Box) so that i can store String objects
		ArrayList<String> cities = new ArrayList<String>();// Default : 10

		cities.add("Bangalore");
		cities.add("Mysore");
		cities.add("Hyd");
		cities.add("CH");
		cities.add("Ahm");
		cities.add("DL");
		cities.add("Mumbai");

		cities.add(3, "GGN"); // removing an element form 3rd index
		System.out.println();

		cities.get(2); // it directly goes to the address and get an elements.

	}

}
