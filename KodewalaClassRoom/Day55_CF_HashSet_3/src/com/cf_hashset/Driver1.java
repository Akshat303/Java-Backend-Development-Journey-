package com.cf_hashset;

public class Driver1
{
	public static void main(String[] args)
	{
		String s1 = "Kodewala";
		String s2 = "Kodewala Academy";

		System.out.println(s1.equals(s2)); // true
		System.out.println(s1.hashCode() + " , " + s2.hashCode());
	}
}