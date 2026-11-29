package code.immutableClasses;

public class ImutableClass1
{

	public static void main(String[] args)
	{
		College col = new College("ISM", "Dhanbad");
		Student s1 = new Student(23, "Akshat", col);

		System.out.println(s1.getName());
		System.out.println(s1.getAge());
		System.out.println(s1.getCol().colName + " " + s1.getCol().add);

		s1.getCol().colName = "BIT";
		s1.getCol().add = "Ranchi";
		System.out.println(s1.getCol().colName + " " + s1.getCol().add);
	}

}

// Not pure Immutable class
class Student
{
	private final int age;
	private final String name;
	private final College coll;

	public Student(int age, String name, College coll)
		{
			this.age = age;
			this.name = name;
			this.coll = coll;
		}

	// Getter
	public int getAge()
	{
		return this.age;
	}

	public String getName()
	{
		return this.name;
	}

	public College getCol()
	{
		return this.coll;
	}

}

// Mutable
class College
{
	String colName;
	String add;

	College(String colName, String add)
		{

			this.colName = colName;
			this.add = add;
		}

}