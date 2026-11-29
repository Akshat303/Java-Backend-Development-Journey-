package code.inputOutput;

import java.io.*;

public class BufferReader
{

	public static void main(String[] args) throws IOException
	{

		InputStreamReader ise = new InputStreamReader(System.in);

		BufferedReader br = new BufferedReader(ise);

		String name = br.readLine();
		System.out.println(name);
	}

}
