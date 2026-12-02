package com.hashset1;

public class MainVistor
{

	public static void main(String[] args)
	{

		VisitorRepository repository = new VisitorRepository();

		VisitorService service = new VisitorService(repository);

		service.registerVisitor("Rahul");
		service.registerVisitor("Amit");
		service.registerVisitor("Rahul");
		service.registerVisitor("Neha");
		service.registerVisitor("Amit");

		service.displayVisitors();
	}
}