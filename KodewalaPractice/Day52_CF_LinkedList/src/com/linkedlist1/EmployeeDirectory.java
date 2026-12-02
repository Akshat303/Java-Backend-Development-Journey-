package com.linkedlist1;

import java.util.LinkedList;

class EmployeeDirectory
{

	private LinkedList<String> employees;

	public EmployeeDirectory()
		{
			employees = new LinkedList<>();
		}

	// Add Employee
	public void addEmployee(String employeeName)
	{
		employees.add(employeeName);
	}

	// Find First Occurrence
	public int findFirstOccurrence(String employeeName)
	{
		System.out.println("EmployeeDirectory.findFirstOccurrence()");
		return employees.indexOf(employeeName);
	}

	// Find Last Occurrence
	public int findLastOccurrence(String employeeName)
	{
		return employees.lastIndexOf(employeeName);
	}

	// Display All Employees
	public void displayEmployees()
	{

		System.out.println("\nEmployee List:");

		for (String employee : employees)
		{
			System.out.println(employee);
		}
	}
}
