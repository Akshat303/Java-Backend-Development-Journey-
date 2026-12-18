package code.enum1;

public class Driver5
{

	public static void main(String[] args)
	{

		// values() --> we can iterate in this enum

		/*
		 * Direction3[] dir = Direction3.values();
		 * 
		 * for (Direction3 direction : dir) { System.out.println(direction); //
		 * System.out.println(direction.name()); }
		 */

		// for (int i = 0; i < dir.length; i++)
		// {
		// System.out.println(dir[i]);
		// }

		// valueOf()--> convert a string into an enum constant

		Direction3 d = Direction3.valueOf("SOUTH");
		System.out.println(d.name());
		System.out.println(d.toString());

		// ordinal() --> give the index of value
		System.out.println(d.ordinal());

		// name() vs toString() --> name is can not be Override, toString can be
		// Override
	}

}

// enum--> not extend but can be implement

enum Direction3
	{
	NORTH, SOUTH, EAST, WEST;

		@Override
		public String toString()
		{
			System.out.println("Override.toString()");
			return this.name() + " Direction3";
		}
	}