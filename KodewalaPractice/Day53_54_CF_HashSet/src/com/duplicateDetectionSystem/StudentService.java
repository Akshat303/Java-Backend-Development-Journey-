package com.duplicateDetectionSystem;

public class StudentService
{

	private StudentRepository repository;

	public StudentService(StudentRepository repository)
		{

			this.repository = repository;
		}

	public void registerStudent(Student student)
	{

		if (repository.addStudent(student))
		{
			System.out.println(student + " Registered");
		}
		else
		{
			System.out.println(student + " Duplicate Found");
		}
	}

	public void displayStudents()
	{

		System.out.println("\nRegistered Students:");

		for (Student student : repository.getAllStudents())
		{

			System.out.println(student);
		}

		System.out.println("\nTotal Students : " + repository.getStudentCount());
	}
}