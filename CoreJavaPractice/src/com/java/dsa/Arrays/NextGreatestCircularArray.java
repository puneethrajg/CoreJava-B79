package com.java.dsa.Arrays;

import java.util.Arrays;

public class NextGreatestCircularArray {

	public static void nextGreatest(int[] arr) {

		for (int i = 0; i < arr.length; i++) {

			for (int j = i; j < arr.length; j++) {

				if (arr[i] < arr[j]) {

					arr[i] = arr[j];
					break;
				}
			}
		}
		System.out.println("After finding next Greatest :" + Arrays.toString(arr));

	}

	public static void main(String[] args) {
		int[] arr = { 1, 9, 7, 13, 17, 13, 1 };
		System.out.println("Original Array :"+Arrays.toString(arr));
		
		NextGreatestCircularArray.nextGreatest(arr);
	}
}
