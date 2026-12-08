package com.java.dsa.Arrays;

public class MaxSubArraySum {
	public static void nextGreater(int[] arr) {

		for (int i = 0; i < arr.length; i++) {

			int next = -1;

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[j] > arr[i]) {
					next = arr[j];
					break;
				}
			}

			System.out.println(arr[i] + " -> " + next);
		}
	}

	public static void main(String[] args) {

//		int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

		int[] arr = { 1, 4, 6, 7, 9, 3, 2 };
		nextGreater(arr);
		int maxSum = Integer.MIN_VALUE;
		int sum = 0;

		for (int i = 0; i < arr.length; i++) {

			sum += arr[i];

			// Edge case

			if (sum < 0) {

				sum = 0;
			}

			// Logic here
			if (maxSum < sum) {

				maxSum = sum;
			}
		}
		System.out.println("Max Sum :" + maxSum);
	}

}
