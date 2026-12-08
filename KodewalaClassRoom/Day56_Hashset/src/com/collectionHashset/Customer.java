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

	@Override
	public boolean equals(Object obj)
	{
		Customer c = (Customer) obj;
		return c.fName.equals(this.fName) & c.lName.equals(this.lName) & c.email.equals(this.email)
				& c.roll == (this.roll);

	}

	@Override
	public int hashCode()
	{
		return Objects.hash(fName, lName, email, roll);
	}

}
