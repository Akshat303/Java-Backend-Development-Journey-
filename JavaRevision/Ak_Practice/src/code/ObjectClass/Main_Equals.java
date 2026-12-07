package code.ObjectClass;

public class Main_Equals
{

	public static void main(String[] args)
	{
		Student st1 = new Student("Akshat", 24);
		Student st2 = new Student("Akshat", 24);

		System.out.println(st1.toString()); // toString Object class method
		System.out.println(st1); // in print statement by default call toString method

		boolean com = st1.equals(st2);
		System.out.println(com);

		System.out.println(st1.hashCode());
		System.out.println(st2.hashCode());

		// Null object
		Student st3 = null;
		System.out.println(st1.equals(st3));

		// Any other data type
		Integer num = 21;
		System.out.println(st1.equals(num));
	}

}

// class Student extends Object --> optional write extends Object
class Student
{
	String name;
	int roll;

	// constructor
	public Student(String name, int roll)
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
			System.out.println("Student.equals()... obj null");
			return false;
		}

		// Check if both classes are of type student
		// If not check --> ClassCastException
		if (obj.getClass() != this.getClass())
		{
			System.out.println("Student.equals()... Other data type");
			return false;
		}

		Student s = (Student) obj; // typecast object to student type b/c obj is Object type
		System.out.println("Student.equals()");
		return (this.name == s.name && this.roll == s.roll);
	}
}