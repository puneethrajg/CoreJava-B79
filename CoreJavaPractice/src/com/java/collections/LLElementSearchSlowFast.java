package com.java.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

public class LLElementSearchSlowFast {

	public static void main(String[] args) {

		LinkedList<Integer> l1 = new LinkedList<>(Arrays.asList(10, 20, 30, 40, 50, 60));

		Iterator<Integer> slow = l1.iterator();
		Iterator<Integer> fast = l1.iterator();

		Integer mid = null;
		boolean fastEndedAfterSecondStep = false;

		while (fast.hasNext() && slow.hasNext()) {

			mid = slow.next();

			fast.next();
			if (fast.hasNext()) {
				fast.next();
				if (fast.hasNext()) {

					fastEndedAfterSecondStep = true;
				}
			}

		}
		if(fastEndedAfterSecondStep && slow.hasNext()) {
			mid = slow.next();
		}
		System.out.println("Mid element :" + mid);
	}
}
