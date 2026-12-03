package com.cf_hashset;

import java.util.HashSet;
import java.util.Set;

public class Driver3
{
	public static void main(String[] args)
	{
		Employee e1 = new Employee("Rakeeb");
		Employee e2 = new Employee("Rakeeb");

		System.out.println(e1.equals(e2)); // false == // without override comes form object class
		System.out.println(e1.hashCode() + " " + e2.hashCode());
		Set<Employee> set = new HashSet<Employee>();

		set.add(e1);
		set.add(e2);
		System.out.println(set.size());
	}
}

class Employee
{

	String name;

	public Employee(String name)
		{
			super();
			this.name = name;
		}

	@Override
	public boolean equals(Object e2)
	{
		System.out.println("Employee.equals().............................");
		Employee emp2 = (Employee) e2; // Object obj = new Employee();
		boolean result = emp2.name.equals(this.name); // equal comes from string class when override
		return result;
	}

	@Override
	public int hashCode()
	{

		int hash = this.name.hashCode();
		return hash;
	}

}
