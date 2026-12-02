package com.registrationSystem;

public class StudentService
{

	private StudentRepository repository;

	public StudentService(StudentRepository repository)
		{
			this.repository = repository;
		}

	public void register(int rollNo)
	{

		if (repository.registerStudent(rollNo))
		{
			System.out.println("Student registered : " + rollNo);
		}
		else
		{
			System.out.println("Duplicate registration : " + rollNo);
		}
	}

	public void displayStudents()
	{

		System.out.println("\nRegistered Students:");
		System.out.println(repository.getAllStudents());

		System.out.println("Total Unique Students : " + repository.getStudentCount());
	}
}