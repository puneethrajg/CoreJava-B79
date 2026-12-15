package com.java.exceptionhandling;

import java.util.Scanner;

public class VehicleRegistration {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the customer age : ");
		try {
			
		
		int customerAge = sc.nextInt();
		
		if(customerAge < 18) {
			throw new InvalidAgeForRegistratonException("Invalid Age! Age miust be greater then 18");
			}
		}catch(InvalidAgeForRegistratonException e) {
			e.printStackTrace();
		}
		System.out.println("Is he qualified for driving test :");
		boolean isDriveTestQualified = sc.nextBoolean();
		
		if(isDriveTestQualified == false) {
			
			throw new DrivingTestNotQualifiedException("Drive test not qualified");
		}
		System.out.println("Enter the amount:");
		double amount = sc.nextDouble();
		
		if(amount < 1500) {
			throw new InsufficientAmountException("Amount Insufficient ! Amount must be 1500");
		}
		System.out.println("Registration Successful!!");
		
				
	}

}
