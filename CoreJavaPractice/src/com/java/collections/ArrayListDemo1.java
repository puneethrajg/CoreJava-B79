package com.java.collections;

import java.util.ArrayList;
import java.util.Collection;

public class ArrayListDemo1 {

	public static void main(String[] args) {

		Collection<Integer> l1 = new ArrayList<>();

		// add() is used to add elements into ArrayList
		l1.add(1999);
		l1.add(2004);
		l1.add(2026);
		l1.add(2020);

		System.out.println(l1);

	}

}
