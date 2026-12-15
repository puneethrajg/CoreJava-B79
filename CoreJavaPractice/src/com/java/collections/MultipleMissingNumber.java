package com.java.collections;

import java.util.ArrayList;
import java.util.List;

public class MultipleMissingNumber {
	
	public static void main(String[] args) {
		
		
		List<Integer> l1 = new ArrayList<>();
		
		l1.add(1);
		l1.add(3);
		l1.add(5);
		l1.add(7);
		
		int min = l1.get(0);
		int max = l1.get(l1.size()-1);
		
		for(int i = min; i < max; i++) {
			
			if(!l1.contains(i)) {
				System.out.println(i);
			}
		}
		
	}

}
