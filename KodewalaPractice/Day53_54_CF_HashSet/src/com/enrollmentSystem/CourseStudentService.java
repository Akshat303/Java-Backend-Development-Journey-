package com.enrollmentSystem;

public class CourseStudentService
{

	private CourseStudentRepository repository;

	public CourseStudentService(CourseStudentRepository repository)
		{

			this.repository = repository;
		}

	public void enrollStudent(CourseStudent student)
	{

		if (repository.enrollStudent(student))
		{

			System.out.println(student + " Enrolled");
		}
		else
		{

			System.out.println(student + " Duplicate Enrollment");
		}
	}

	public void checkStudent(CourseStudent student)
	{

		if (repository.studentExists(student))
		{

			System.out.println(student + " Found");
		}
		else
		{

			System.out.println(student + " Not Found");
		}
	}

	public void displayAllStudents()
	{

		System.out.println("\nEnrolled Students:");

		for (CourseStudent student : repository.getAllStudents())
		{

			System.out.println(student);
		}

		System.out.println("\nTotal Students : " + repository.getTotalStudents());
	}
}
