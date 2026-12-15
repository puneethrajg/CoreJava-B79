package com.java.collections;

import java.util.Arrays;
import java.util.LinkedList;

public class FindElementLinkedList {
	public static void main(String[] args) {
		LinkedList<Integer> num = new LinkedList<>(Arrays.asList(10, 20, 30, 40, 50));

		Integer midIndex = (num.size() / 2);

		Integer mid = null;

		mid = num.get(midIndex);

		System.out.println("Middle Element :" + mid);

	}

}
