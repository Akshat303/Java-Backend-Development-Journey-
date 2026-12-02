package com.cityManagement;

import java.util.HashSet;
import java.util.Set;

public class CityRepository
{

	private Set<String> cities = new HashSet<>();

	public boolean addCity(String city)
	{
		return cities.add(city);
	}

	public boolean removeCity(String city)
	{
		return cities.remove(city);
	}

	public boolean containsCity(String city)
	{
		return cities.contains(city);
	}

	public Set<String> getAllCities()
	{
		return cities;
	}

	public int getCityCount()
	{
		return cities.size();
	}
}
