package com.java.dsa.twodimensionalArrays;

public class InclusionsOf2DArrays {

	public static void main(String[] args) {

		int[][] arr = { { 1, 2 }, { 2, 10 }, { 3, 9 }, { 5, 8 } };

		for (int i = 0; i < arr.length; i++) {
			int start = arr[i][0];
			int end = arr[i][1];

			for (int j = 0; j < arr.length; j++) {
				
				if(i == j) {
					continue;
				}
				if (start >= end) {
					System.out.print(1);

				}else {
					
					System.out.print(0);
				}
//				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}

}
