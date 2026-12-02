package com.java.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

// Unchecked Exceptions -> NullPointerException, ArrayIndexOut, StringIndexOut, ArithmeticException....
public class UncheckedExceptionDemo {

	public static void main(String[] args) {

		int[] arr = { 10, 20, 30, 40, 50 };

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a :");
		int a = sc.nextInt();

		System.out.println("Enter b :");

		int b = sc.nextInt();

		String str = null;

		System.out.println("Enter the number to search element in array :");
		int ele = sc.nextInt();

		try {
			System.out.println("Division : " + a / b);

			System.out.println("String length : " + str.length());

			for (int i = 0; i < arr.length; i++) {
				if (arr[i] == ele) {
					System.out.println("Element is at : " + i);
				}
			}

		} catch (ArithmeticException | NullPointerException | ArrayIndexOutOfBoundsException | InputMismatchException e) {
			e.printStackTrace();
		} finally {

			System.out.println("Finally block exceuted!");
		}

	}

}
