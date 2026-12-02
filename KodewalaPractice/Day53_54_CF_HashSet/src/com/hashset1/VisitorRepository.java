package com.hashset1;

import java.util.HashSet;
import java.util.Set;

public class VisitorRepository
{

	private Set<String> visitors = new HashSet<>();

	public boolean addVisitor(String visitorName)
	{
		return visitors.add(visitorName);
	}

	public Set<String> getAllVisitors()
	{
		return visitors;
	}

	public int getVisitorCount()
	{
		return visitors.size();
	}
}