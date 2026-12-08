package code.ObjectClass;

import java.util.Objects;

public class Main_HashCode
{

	public static void main(String[] args)
	{
		Student2 st1 = new Student2("Akshat", 24);
		Student2 st2 = new Student2("Akshat", 24);

		System.out.println(st1.toString()); // toString Object class method
		System.out.println(st1); // in print statement by default call toString method

		boolean com = st1.equals(st2);
		System.out.println(com);

		System.out.println(st1.hashCode() == st2.hashCode());

		System.out.println(st1.hashCode());
		System.out.println(st2.hashCode());

		// Null object
		Student2 st3 = null;
		System.out.println(st1.equals(st3));

		// Any other data type
		Integer num = 21;
		System.out.println(st1.equals(num));
	}

}

// class Student2 extends Object --> optional write extends Object
class Student2
{
	String name;
	int roll;

	// constructor
	public Student2(String name, int roll)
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

	@Override
	public boolean equals(Object obj)
	{
		// if Compare same obj then direct return true
		if (this == obj)
			return true;

		if (obj == null)
		{
			System.out.println("Student2.equals()... obj null");
			return false;
		}

		// Check if both classes are of type Student2
		// If not check --> ClassCastException
		if (obj.getClass() != this.getClass())
		{
			System.out.println("Student2.equals()... Other data type");
			return false;
		}

		Student2 s = (Student2) obj; // typecast object to Student2 type b/c obj is Object type
		System.out.println("Student2.equals()");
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
}
