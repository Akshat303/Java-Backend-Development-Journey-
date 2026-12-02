package com.hashset1;

public class VisitorService
{

	private VisitorRepository repository;

	public VisitorService(VisitorRepository repository)
		{
			this.repository = repository;
		}

	public void registerVisitor(String visitorName)
	{

		boolean added = repository.addVisitor(visitorName);

		if (added)
		{
			System.out.println(visitorName + " registered successfully.");
		}
		else
		{
			System.out.println(visitorName + " already exists.");
		}
	}

	public void displayVisitors()
	{
		System.out.println("\nUnique Visitors:");
		System.out.println(repository.getAllVisitors());

		System.out.println("Total Unique Visitors: " + repository.getVisitorCount());
	}
}