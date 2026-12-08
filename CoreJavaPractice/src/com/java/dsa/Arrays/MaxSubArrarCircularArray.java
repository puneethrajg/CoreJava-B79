package com.java.dsa.Arrays;

public class MaxSubArrarCircularArray {

	public static void main(String[] args) {

		int[] arr = { 5, -3, 6, 3, 7, 8 };

		int maxSum = Integer.MIN_VALUE;

		for (int i = 0; i < arr.length; i++) {

			int cnt = 0;
			int sum = 0;
			int j = i;
			while (cnt < 3) {

				sum += arr[j];

				j = (j + 1) % arr.length;
				cnt++;

			}

			if (sum > maxSum) {
				maxSum = sum;
			}
		}

		System.out.println(maxSum);
	}
}
