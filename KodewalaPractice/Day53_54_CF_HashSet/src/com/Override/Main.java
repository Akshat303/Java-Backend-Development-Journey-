package com.Override;

import java.util.HashSet;

public class Main
{

	public static void main(String[] args)
	{

		Employee e1 = new Employee(101, "Akshat");

		Employee e2 = new Employee(101, "Akshat");

		System.out.println(e1.hashCode());
		System.out.println(e2.hashCode());

		System.out.println(e1.equals(e2));

		HashSet<Employee> employees = new HashSet<>();

		employees.add(e1);
		employees.add(e2);

		System.out.println
		("Total Employees : " + employees.size());
	}
}
