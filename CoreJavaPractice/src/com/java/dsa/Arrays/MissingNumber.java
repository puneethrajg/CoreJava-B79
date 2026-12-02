package com.java.dsa.Arrays;

public class MissingNumber {

	public static void main(String[] args) {

		int[] arr = { 0, 1, 2, 3, 5 };

		
		int naturalSum = 0;
		int arrSum = 0;
		
		int missingNumber = 0;

		
		
			
			naturalSum += arr.length * (arr.length + 1)/2;
			
		
		
		for (int i = 0; i < arr.length; i++) {
			
			arrSum += arr[i];	
		}
		missingNumber = naturalSum - arrSum;
		
		System.out.println("Missing Number :"+missingNumber);
	}

}
