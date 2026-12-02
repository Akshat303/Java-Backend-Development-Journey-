package pdf.collection;

import java.util.ArrayList;

public class CfUserDefineDataType
{

	public static void main(String[] args)
	{
		ArrayList<Student> st = new ArrayList<Student>();
		st.add(new Student(101, "Akshat"));
		st.add(new Student(103, "Ravi"));
		st.add(new Student(105, "Rakesh"));
		st.add(new Student(101, "Akshat"));

		for (Student s : st)
		{
			System.out.println(s.id + " " + s.name);
		}

	}

}

class Student
{
	int id;
	String name;

	public Student(int id, String name)
		{
			super();
			this.id = id;
			this.name = name;
		}

}