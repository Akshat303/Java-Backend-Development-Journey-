package com.enrollmentSystem;

import java.util.HashSet;
import java.util.Set;

public class CourseStudentRepository
{

	private Set<CourseStudent> students = new HashSet<>();

	public boolean enrollStudent(CourseStudent student)
	{

		return students.add(student);
	}

	public boolean studentExists(CourseStudent student)
	{

		return students.contains(student);
	}

	public Set<CourseStudent> getAllStudents()
	{
		return students;
	}

	public int getTotalStudents()
	{
		return students.size();
	}
}