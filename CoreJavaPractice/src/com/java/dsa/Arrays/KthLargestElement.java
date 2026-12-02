package com.java.dsa.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class KthLargestElement {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

//		System.out.println("Enter the size of array :");
//		int size = sc.nextInt();
//
//		int[] arr = new int[size];
//
//		System.out.println("Enter the elements in Array :");
//		for (int ele = 0; ele < arr.length; ele++) {
//			arr[ele] = sc.nextInt();
//		}
		int[] arr = { 4, 5, 7, 1, 3 };
		System.out.println("Enter the value of K :");
		int k = sc.nextInt();
		
		
		for (int i = 0; i < arr.length; i++) {
			int max = Integer.MIN_VALUE;
							
			for(int j = i + 1; j < arr.length; j++) {
				
				
			}
				

			

		}
		System.out.println(Arrays.toString(arr));
		System.out.println("K-th Largest Element :" + arr[k - 1]);
	}

}
