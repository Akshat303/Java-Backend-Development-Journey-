package com.linkedlist1;

public class EmployeeApp
{

	public static void main(String[] args)
	{

		EmployeeDirectory directory = new EmployeeDirectory();

		directory.addEmployee("Rahul");
		directory.addEmployee("Aman");
		directory.addEmployee("Rahul");
		directory.addEmployee("Sonu");
		directory.addEmployee("Rahul");

		directory.displayEmployees();

		String searchName = "Rahul";

		int firstIndex = directory.findFirstOccurrence(searchName);

		int lastIndex = directory.findLastOccurrence(searchName);

		System.out.println("\nEmployee Name : " + searchName);

		System.out.println("First Occurrence : " + firstIndex);

		System.out.println("Last Occurrence : " + lastIndex);
	}
}
