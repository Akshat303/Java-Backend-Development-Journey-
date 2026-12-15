package code.enum1;

public class Demo4
{

	public static void main(String[] args)
	{

		Direction2.NORTH.move();
		Direction2.SOUTH.move();
		Direction2.EAST.move();
		Direction2.WEST.move();
	}
}

enum Direction2
	{

	NORTH
	{
		@Override
		public void move()
		{
			System.out.println("Move up (Y + 1)");
		}
	},

	SOUTH
	{
		@Override
		public void move()
		{
			System.out.println("Move down (Y - 1)");
		}
	},

	EAST
	{
		@Override
		public void move()
		{
			System.out.println("Move right (X + 1)");
		}
	},

	WEST
	{
		@Override
		public void move()
		{
			System.out.println("Move left (X - 1)");
		}
	};

		// Abstract method
		public abstract void move();
	}