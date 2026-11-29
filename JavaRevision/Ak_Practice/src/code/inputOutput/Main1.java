package code.inputOutput;

import java.io.IOException;

public class Main1
{

	public static void main(String[] args) throws IOException
	{
		System.out.println("Enter Alphabate ");
		int x = System.in.read();

		System.out.println(x);
		System.out.println((char) x); // Type casting

	}

}
// A --> 65 --> Binary form of 65
