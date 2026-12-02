package com.Funtion_Method;

public class Swap
{

	public static void main(String[] args)
	{
		int a = 10;
		int b = 22;

		// Swap no code
		// int temp = a;
		// a = b;
		// b = temp;
		// System.out.println(a + " " + b);

		// swap with method call

		swapping(a, b);
		System.out.println(a + " " + b); // a = 22 b= 10

		String name = "Akshat srivastava";
		changeName(name);
		System.out.println(name);

	}

	static void changeName(String name)
	{
		name = "Abhi singh";
		// System.out.println(name);

	}

	static void swapping(int a, int b)
	{
		int temp = a;
		a = b;
		b = temp;
	}

}
