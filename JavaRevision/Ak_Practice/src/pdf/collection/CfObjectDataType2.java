package pdf.collection;

import java.util.HashSet;
import java.util.Set;

public class CfObjectDataType2
{

	public static void main(String[] args)
	{
		Set<Object> obj = new HashSet<Object>();

		obj.add(122);
		obj.add("Akshat");
		obj.add(12.90);
		obj.add(true);
		obj.add("Akshat");

		System.out.println(obj);

	}

}
