package com.linkedlist1;

import java.util.LinkedList;

public class EmployeeSearch
{

	public static void main(String[] args)
	{

		// Creating LinkedList
		LinkedList<String> employees = new LinkedList<>();

		// Adding Employees
		employees.add("Rahul");
		employees.add("Sonu");
		employees.add("Akshat");
		employees.add("Aman");
		employees.add("Vikas");

		// Employee to Search
		String searchEmployee = "Akshat";

		// Searching
		if (employees.contains(searchEmployee))
		{
			System.out.println(searchEmployee + " Found");
		}
		else
		{
			System.out.println(searchEmployee + " Not Found");
		}
	}
}
