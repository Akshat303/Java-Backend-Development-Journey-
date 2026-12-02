package com.enrollmentSystem;

import java.util.Objects;

public class CourseStudent
{

	private int id;
	private String name;

	public CourseStudent(int id, String name)
		{
			this.id = id;
			this.name = name;
		}

	public int getId()
	{
		return id;
	}

	public String getName()
	{
		return name;
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(id, name);
	}

	@Override
	public boolean equals(Object obj)
	{

		if (this == obj)
		{
			return true;
		}

		if (obj == null || getClass() != obj.getClass())
		{
			return false;
		}

		CourseStudent other = (CourseStudent) obj;

		return id == other.id && Objects.equals(name, other.name);
	}

	@Override
	public String toString()
	{

		return "CourseStudent{" + "id=" + id + ", name='" + name + '\'' + '}';
	}
}
