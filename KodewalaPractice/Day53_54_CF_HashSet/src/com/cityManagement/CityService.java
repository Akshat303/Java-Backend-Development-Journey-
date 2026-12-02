package com.cityManagement;

public class CityService
{

	private CityRepository repository;

	public CityService(CityRepository repository)
		{
			this.repository = repository;
		}

	public void registerCity(String city)
	{

		if (repository.addCity(city))
		{
			System.out.println(city + " added successfully.");
		}
		else
		{
			System.out.println(city + " already exists.");
		}
	}

	public void deleteCity(String city)
	{

		if (repository.removeCity(city))
		{
			System.out.println(city + " removed successfully.");
		}
		else
		{
			System.out.println(city + " not found.");
		}
	}

	public void checkCity(String city)
	{

		if (repository.containsCity(city))
		{
			System.out.println(city + " is available.");
		}
		else
		{
			System.out.println(city + " is not available.");
		}
	}

	public void displayCities()
	{

		System.out.println("\nAvailable Cities:");
		System.out.println(repository.getAllCities());

		System.out.println("Total Cities: " + repository.getCityCount());
	}
}