package com.java.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MergeTwoLists {
	public static void main(String[] args) {

		List<Integer> l1 = new ArrayList<>(Arrays.asList(1, 3, 5));

		List<Integer> l2 = new ArrayList<>(Arrays.asList(2, 4, 6));

		List<Integer> l3 = new ArrayList<>();

		l3.addAll(l1);
		l3.addAll(l2);
		Collections.sort(l3);
		System.out.println(l3);

	}

}
