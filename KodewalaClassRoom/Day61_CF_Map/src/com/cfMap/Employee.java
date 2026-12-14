package com.cfMap;

class Employee implements Comparable<Employee>
{
	String empId;

	public Employee(String empId)
		{
			this.empId = empId;
		}

	@Override
	public int compareTo(Employee other)
	{
		if (this.empId == null && other.empId == null)
			return 0;
		if (this.empId == null)
			return -1;
		if (other.empId == null)
			return 1;
		return this.empId.compareTo(other.empId);
	}

	@Override
	public String toString()
	{
		return empId;
	}
}

class Name
{
	String name;

	public Name(String name)
		{
			this.name = name;
		}

	@Override
	public String toString()
	{
		return name;
	}
}