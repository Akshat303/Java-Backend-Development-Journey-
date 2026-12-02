package pdf.collection;

import java.util.HashSet;
import java.util.Set;

public class CfUserDefineDataType2
{

	public static void main(String[] args)
	{
		Set<Student2> st = new HashSet<Student2>();
		st.add(new Student2(101, "Akshat"));
		st.add(new Student2(103, "Ravi"));
		st.add(new Student2(105, "Rakesh"));
		st.add(new Student2(101, "Akshat"));

//		System.out.println(st);

		for (Student2 s : st)
		{
			System.out.println(s.id + " " + s.name);
		}

	}

}

class Student2
{
	int id;
	String name;

	public Student2(int id, String name)
		{
			super();
			this.id = id;
			this.name = name;
		}

}