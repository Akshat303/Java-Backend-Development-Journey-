package code.immutableClasses;

public class ImutableClass2
{

	public static void main(String[] args)
	{
		College2 col = new College2("ISM", "Dhanbad");
		Student2 s1 = new Student2(23, "Akshat", col);

		System.out.println(s1.getName());
		System.out.println(s1.getAge());
		System.out.println(s1.getCol().colName + " " + s1.getCol().add);

		s1.getCol().colName = "BIT";
		s1.getCol().add = "Ranchi";
		System.out.println(s1.getCol().colName + " " + s1.getCol().add); // not change
	}

}

// pure Immutable class
// Defensive copy of college (non primitive)
class Student2
{
	private final int age;
	private final String name;
	private final College2 coll;

	public Student2(int age, String name, College2 coll)
		{
			this.age = age;
			this.name = name;
			this.coll = new College2(coll.colName, coll.add);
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

	public College2 getCol()
	{
		return new College2(this.coll.colName, this.coll.add);
	}

}

// Mutable
class College2
{
	String colName;
	String add;

	College2(String colName, String add)
		{

			this.colName = colName;
			this.add = add;
		}

}
