package com.registrationSystem;

import java.util.HashSet;
import java.util.Set;

public class StudentRepository
{

	private Set<Integer> students = new HashSet<>();

	public boolean registerStudent(int rollNo)
	{
		return students.add(rollNo);
	}

	public Set<Integer> getAllStudents()
	{
		return students;
	}

	public int getStudentCount()
	{
		return students.size();
	}
}