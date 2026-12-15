package com.java.exceptionhandling;

public class InvalidLicenseNumberException extends RuntimeException{
	
	public InvalidLicenseNumberException(String message) {
		
		super(message);
	}

}
