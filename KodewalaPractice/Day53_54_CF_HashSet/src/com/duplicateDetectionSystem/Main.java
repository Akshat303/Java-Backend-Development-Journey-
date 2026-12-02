package com.duplicateDetectionSystem;

public class Main
{

	public static void main(String[] args)
	{

		StudentRepository repository = new StudentRepository();

		StudentService service = new StudentService(repository);

		service.registerStudent(new Student(101, "Akshat"));

		service.registerStudent(new Student(102, "Rahul"));

		service.registerStudent(new Student(101, "Akshat"));

		service.registerStudent(new Student(103, "Neha"));

		service.displayStudents();
	}
}
