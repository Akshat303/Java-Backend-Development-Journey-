package mcq.test;

import java.util.*;

public class ListExample
{
	public static void main(String[] args)
	{
		List<Integer> base = new ArrayList<>(List.of(1, 2, 3, 4, 5));
		List<Integer> sub = base.subList(1, 4);
		sub.set(0, 99); // subList returns a view of the original list, not a copy. sub index 0 is base
						// index 1, so the write changes the base list.
		System.out.println(base);
		System.out.println(sub);
	}
}
