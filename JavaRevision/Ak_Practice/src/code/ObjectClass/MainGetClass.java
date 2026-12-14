package code.ObjectClass;

import java.util.Objects;

public class MainGetClass
{

	public static void main(String[] args)
	{
		Student3 st1 = new Student3("Akshat", 24);
		Student3 st2 = new Student3("Akshat", 24);

		// System.out.println(st1);
		System.out.println(st1.getClass().getName()); // return class type object
		System.out.println(st2.getClass().getName()); // return class type object
		System.out.println(st1.getClass()); // return class type object

		System.out.println(st1.equals(st2));

		System.out.println(st1.hashCode() == st2.hashCode());

		System.out.println(st1.hashCode());
		System.out.println(st2.hashCode());

		System.out.print("InstanceOf --> ");
		System.out.println(st1 instanceof Student3);
		System.out.println(st1 instanceof Object);
	}

}

// Instance operator --> Check if an object instance of a class or any of its
// sub class

class Student3
{
	String name;
	int roll;

	// constructor
	public Student3(String name, int roll)
		{
			super();
			this.name = name;
			this.roll = roll;
		}

	// Override

	@Override
	public String toString()
	{
		return (name + "," + roll);
	}

	// override .equal
	@Override
	public boolean equals(Object obj)
	{

		if (this == obj)
			return true;

		if (obj == null)
		{

			return false;
		}

		if (obj.getClass() != this.getClass())
		{

			return false;
		}

		Student3 s = (Student3) obj;

		return (this.name == s.name && this.roll == s.roll);
	}

	// HashCode override

	@Override
	public int hashCode()
	{

		// java do internally
		/*
		 * int result = 17; // prime no > 0
		 * 
		 * result = result * 31 + roll; result = result * 31 + ((name == null) ? 0 :
		 * name.hashCode()); return result;
		 */
		return Objects.hash(name, roll);
	}

	// get class override
}
