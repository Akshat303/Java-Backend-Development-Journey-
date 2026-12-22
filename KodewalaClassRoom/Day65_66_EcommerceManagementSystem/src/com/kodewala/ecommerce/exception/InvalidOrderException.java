package com.kodewala.ecommerce.exception;

public class InvalidOrderException extends Exception
{

	// Initializes the exception message
	public InvalidOrderException(String message)
		{
			super(message);
		}
}