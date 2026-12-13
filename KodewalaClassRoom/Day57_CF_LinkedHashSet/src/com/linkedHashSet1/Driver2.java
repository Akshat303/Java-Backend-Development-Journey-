package com.linkedHashSet1;

import java.util.TreeSet;

public class Driver2
{

	public static void main(String[] args)
	{

		TreeSet<Employee> ts = new TreeSet<Employee>();

		ts.add(new Employee());
		ts.add(new Employee());
		ts.add(new Employee());
		System.out.println(ts.size());
	}

}

class Employee implements Comparable<Employee>
{

	@Override
	public int compareTo(Employee o)
	{
		return 0;
	}
}