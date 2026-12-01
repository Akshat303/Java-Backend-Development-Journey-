package com.linkedlist1;

public class MainBrowserHistory
{

	public static void main(String[] args)
	{

		BrowserHistory browser = new BrowserHistory();

		browser.visitPage("Google");
		browser.visitPage("YouTube");
		browser.visitPage("LinkedIn");
		browser.visitPage("GitHub");

		System.out.println("Current Page : " + browser.getCurrentPage());

		System.out.println("\nUser Pressed Back");

		String removedPage = browser.goBack();

		System.out.println("Removed Page : " + removedPage);

		System.out.println("Current Page : " + browser.getCurrentPage());

		browser.displayHistory();
	}
}