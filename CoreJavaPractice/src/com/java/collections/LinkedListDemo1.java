package com.java.collections;

import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo1 {

	public static void main(String[] args) {
		
		List<Integer> l = new LinkedList<>();
		
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		System.out.println("After adding elements : "+l);
		
		l.addFirst(50);
		System.out.println("After adding at first : "+l);
		
		l.addLast(60);
		System.out.println("After adding at last : "+l);
		
		System.out.println(l.getFirst());
		
		System.out.println(l.getLast());
		
		l.removeFirst();
		System.out.println("After removing first :"+l);
		
		l.removeLast();
		System.out.println("After removing last element :"+l);
		
		int ele = 30;
		for(int n : l) {
			
			if(l.contains(ele)) {
				System.out.println("element found");
				break;
			}
		}
		
		
	}
}
