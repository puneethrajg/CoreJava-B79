package com.java.collections;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ReverseLinkedListDemo {

	public static void main(String[] args) {
		
		List<Integer> l = new LinkedList<>();
		
		List<Integer> reversedL = new LinkedList<>();
		
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);
		System.out.println("Original LinkedList :"+l);
		Iterator<Integer> itr = l.iterator();
		
		while(itr.hasNext()) {
			
			Integer ele = itr.next();
			reversedL.addFirst(ele);
		}
		System.out.println("Reversed LinkedList :"+reversedL);
		
		
		
	}
}
