package code.inputOutput;

import java.util.Scanner;

public class ScannerPractice
{

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in); // System.in --> Take input from keyboard

//		String name = sc.nextLine(); // print line
//		System.out.println(name);
//
//		String name1 = sc.next(); // print 1st word
//		System.out.println(name1);
		
		int num1 = sc.nextInt();
		System.out.println(num1);
		
		
		sc.close();
	}

}
