package com.kodewala.ecommerce.exception;

public class InsufficientStockException extends Exception
{

	// Initializes the exception message
	public InsufficientStockException(String message)
		{
			super(message);
		}
}
