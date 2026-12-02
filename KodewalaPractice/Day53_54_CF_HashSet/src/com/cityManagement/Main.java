package com.cityManagement;

public class Main
{

	public static void main(String[] args)
	{

		CityRepository repository = new CityRepository();

		CityService service = new CityService(repository);

		service.registerCity("Delhi");
		service.registerCity("Mumbai");
		service.registerCity("Chennai");
		service.registerCity("Delhi");

		System.out.println();

		service.checkCity("Delhi");

		System.out.println();

		service.deleteCity("Chennai");

		System.out.println();

		service.displayCities();
	}
}