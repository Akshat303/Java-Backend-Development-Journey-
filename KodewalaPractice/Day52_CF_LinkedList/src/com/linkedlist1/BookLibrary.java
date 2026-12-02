package com.linkedlist1;

import java.util.LinkedList;

class BookLibrary
{

	private LinkedList<String> books;

	public BookLibrary()
		{
			books = new LinkedList<>();
		}

	// Add Book
	public void addBook(String bookName)
	{
		books.add(bookName);
	}

	// Add First Book
	public void addBookAtFirst(String bookName)
	{
		books.addFirst(bookName);
	}

	// Add Last Book
	public void addBookAtLast(String bookName)
	{
		books.addLast(bookName);
	}

	// Search Book
	public boolean searchBook(String bookName)
	{
		return books.contains(bookName);
	}

	// Remove Book
	public void removeBook(String bookName)
	{

		if (books.remove(bookName))
		{
			System.out.println(bookName + " removed successfully.");
		}
		else
		{
			System.out.println(bookName + " not found.");
		}
	}

	// First Book
	public String getFirstBook()
	{
		return books.getFirst();
	}

	// Last Book
	public String getLastBook()
	{
		return books.getLast();
	}

	// Total Books
	public int getTotalBooks()
	{
		return books.size();
	}

	// Display Books
	public void displayBooks()
	{

		System.out.println("\nLibrary Books:");

		for (String book : books)
		{
			System.out.println(book);
		}
	}
}
