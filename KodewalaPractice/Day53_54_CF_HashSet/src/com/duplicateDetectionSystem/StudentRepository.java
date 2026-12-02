package com.duplicateDetectionSystem;

import java.util.HashSet;
import java.util.Set;

public class StudentRepository
{

	private Set<Student> students = new HashSet<>();

	public boolean addStudent(Student student)
	{
		return students.add(student);
	}

	public Set<Student> getAllStudents()
	{
		return students;
	}

	public int getStudentCount()
	{
		return students.size();
	}
}