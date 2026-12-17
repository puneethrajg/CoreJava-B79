package com.java.collections;

public class SumOfObjectArray {

	public static void main(String[] args) {

		Object[] arr = {10, new Object[] {20,90}, 40, new Object[] {50, new Object[] {60,70}}};
		
		for(Object n : arr) {
			
			for(int i = 0; i < arr.length; i++) {
				System.out.println("Int :"+arr[i]);
			}
			System.out.println("Object :"+n);
		}
	}

}
