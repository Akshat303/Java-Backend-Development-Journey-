package code.enum1;

public class EnumDriection
{

	public static void main(String[] args)
	{
		Direction d = Direction.NORTH;
		System.out.println(d.getDegree());

	}

}

enum Direction
	{
	NORTH(0), SOUTH(180), EAST(90), WEST(270);

		private int degree;

		private Direction(int degree)
			{
				this.degree = degree;
			}

		public int getDegree()
		{
			return this.degree;
		}

	}

/* inside the compiler do like this
 * final class Direction extends Enum<Direction> {
 * 
 * public static final Direction NORTH = new Direction(0); public static final
 * Direction EAST = new Direction(90); public static final Direction SOUTH = new
 * Direction(180); public static final Direction WEST = new Direction(270);
 * 
 * private int degrees;
 * 
 * private Direction(int degrees) { this.degrees = degrees; }
 * 
 * public int getDegrees() { return degrees; } }
 */
