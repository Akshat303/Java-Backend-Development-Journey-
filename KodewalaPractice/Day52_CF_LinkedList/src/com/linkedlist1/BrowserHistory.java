package com.linkedlist1;

import java.util.LinkedList;
/*
visitPage()     -> O(1)

goBack()        -> O(1)

getCurrentPage()-> O(1)

displayHistory()-> O(N)
 */

//Responsible only for managing browser history
class BrowserHistory
{

	private LinkedList<String> history;

	public BrowserHistory()
		{
			history = new LinkedList<>();
		}

	// Visit a new page
	public void visitPage(String pageName)
	{
		history.addLast(pageName);
	}

	// Back operation
	public String goBack()
	{

		if (history.isEmpty())
		{
			return "No History Available";
		}

		return history.removeLast();
	}

	// Current Page
	public String getCurrentPage()
	{

		if (history.isEmpty())
		{
			return "No Page Available";
		}

		return history.getLast();
	}

	// Display History
	public void displayHistory()
	{

		System.out.println("\nBrowser History:");

		for (String page : history)
		{
			System.out.println(page);
		}
	}
}