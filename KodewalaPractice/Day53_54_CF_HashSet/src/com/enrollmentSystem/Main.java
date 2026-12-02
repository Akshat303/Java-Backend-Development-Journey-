package com.enrollmentSystem;

public class Main
{

	public static void main(String[] args)
	{

		CourseStudentRepository repository = new CourseStudentRepository();

		CourseStudentService service = new CourseStudentService(repository);

		service.enrollStudent(new CourseStudent(1, "Akshat"));

		service.enrollStudent(new CourseStudent(2, "Rahul"));

		service.enrollStudent(new CourseStudent(3, "Neha"));

		service.enrollStudent(new CourseStudent(1, "Akshat"));

		service.enrollStudent(new CourseStudent(4, "Sonu"));

		service.enrollStudent(new CourseStudent(2, "Rahul"));

		service.enrollStudent(new CourseStudent(5, "Aman"));

		System.out.println();

		service.checkStudent(new CourseStudent(3, "Neha"));

		System.out.println();

		service.displayAllStudents();
	}
}