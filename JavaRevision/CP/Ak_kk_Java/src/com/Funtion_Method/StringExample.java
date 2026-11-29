package com.Funtion_Method;

import java.util.Scanner;

public class StringExample
{

	public static void main(String[] args)
	{
		String mess = greet();
		System.out.println(mess);

		String mes = greet2("Hi Akshat");
		System.out.println(mes);

		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter name ");
		String name = sc.nextLine();
		String personalMess = myGreet("Hi " + name);
		System.out.println(personalMess);
	}

	private static String myGreet(String mes)
	{

		return mes;
	}

	// return type String
	static String greet()
	{
		String greeting = "Hello Funtion";
		return greeting;
	}

	static String greet2(String a)
	{

		return a;
	}
}
