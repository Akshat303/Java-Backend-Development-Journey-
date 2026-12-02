package com.linkedlist1;

public class LibraryApp
{

	public static void main(String[] args)
	{

		BookLibrary library = new BookLibrary();

		// Add Books
		library.addBook("Java");
		library.addBook("Spring Boot");
		library.addBook("Hibernate");
		library.addBook("Microservices");
		library.addBook("MySQL");

		System.out.println("Initial Library");
		library.displayBooks();

		// Add First
		library.addBookAtFirst("DSA");

		// Add Last
		library.addBookAtLast("Docker");

		// Search
		String searchBook = "Spring Boot";

		if (library.searchBook(searchBook))
		{
			System.out.println("\nBook Found : " + searchBook);
		}
		else
		{
			System.out.println("\nBook Not Found");
		}

		// Remove
		library.removeBook("Hibernate");

		System.out.println("\nFirst Book : " + library.getFirstBook());

		System.out.println("Last Book : " + library.getLastBook());

		System.out.println("Total Books : " + library.getTotalBooks());

		System.out.println("\nFinal Library");

		library.displayBooks();
	}
}