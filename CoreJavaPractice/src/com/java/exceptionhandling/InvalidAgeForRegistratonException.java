package com.java.exceptionhandling;

public class InvalidAgeForRegistratonException extends RuntimeException{
	
	public InvalidAgeForRegistratonException(String message) {
		
		super(message);
	}

}
