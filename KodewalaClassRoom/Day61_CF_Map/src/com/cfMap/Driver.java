package com.cfMap;

import java.util.Map;
import java.util.TreeMap;

public class Driver
{
	public static void main(String[] args)
	{
		TreeMap<Employee, Name> map = new TreeMap<>();

		map.put(new Employee("Emp123"), new Name("Asif"));
		map.put(new Employee("Emp554"), new Name("Amar"));
		map.put(new Employee("Emp789"), new Name("Rohit"));
		map.put(new Employee("Emp564"), new Name("Ranjit"));
		map.put(new Employee("Emp324"), new Name("Karan"));
		// Duplicate key ("Emp123") -> compareTo returns 0, updates value
		map.put(new Employee("Emp123"), new Name("Asif Updated"));
		// Case-sensitive key ("EMP123") -> distinct entry sorted before lowercase 'm'
		map.put(new Employee("EMP123"), new Name("Asif Upper"));

		for (Map.Entry<Employee, Name> entry : map.entrySet())
		{
			System.out.println(entry.getKey().empId + " -> " + entry.getValue().name);
		}
	}
}