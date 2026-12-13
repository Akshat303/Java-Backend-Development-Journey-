package com.collectionHashset;

import java.util.Objects;

public class Customer
{
	String fName;
	String lName;
	String email;
	int roll;

	public Customer(String fName, String lName, String email, int roll)
		{
			super();
			this.fName = fName;
			this.lName = lName;
			this.email = email;
			this.roll = roll;
		}

	/*
	 * @Override public boolean equals(Object obj) { if (this == obj) // this == obj
	 * → Same object check. return true;
	 * 
	 * if (!(obj instanceof Customer)) // instanceof → Customer object check + null
	 * safety. return false;
	 * 
	 * Customer c = (Customer) obj; return c.fName.equals(this.fName) &
	 * c.lName.equals(this.lName) & c.email.equals(this.email) & c.roll ==
	 * (this.roll);
	 * 
	 * }
	 */

	@Override
	public int hashCode()
	{
		// return this.fName.hashCode() + this.lName.hashCode() + this.email.hashCode()
		// + this.roll.hashCode();

//		return Objects.hash(fName, lName, email, roll);
		return 544321234;
	}

}
