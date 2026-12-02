package com.hashset1;

public class Driver1
{

	public static void main(String[] args)
	{

		String city = "BLR";
		int hash = city.hashCode();
		System.out.println(hash);

		Person p = new Person();
		Person p1 = new Person();
		System.out.println(p.hashCode());
		System.out.println(p1.hashCode());
	}

}

class Person
{
}