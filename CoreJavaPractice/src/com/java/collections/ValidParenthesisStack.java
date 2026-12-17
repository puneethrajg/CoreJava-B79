package com.java.collections;

import java.util.Stack;

public class ValidParenthesisStack {

	public static void main(String[] args) {

		Stack<Character> stack = new Stack<>();

		boolean isEqual = true;
		String brackets = "({[]})";

		for (int i = 0; i < brackets.length(); i++) {

			
			char ch = brackets.charAt(i);

			if (ch == '{' || ch == '[' || ch == '(') {
				stack.push(ch);
			}else if(ch == '}' || ch == ']' || ch == ')') {
				
				if(stack.isEmpty()) {
					isEqual = false;
					break;
				}
				
				char top = stack.pop();
				
				if((ch == '}' && top != '{') || (ch == ']' && top != '[') || (ch == '(' && top != ')')) {
					
					isEqual = false;
					break;
				}
			}
			
		}
		
		
		if(!stack.isEmpty()) {
			isEqual = false;
			
		}
		if (isEqual) {
            System.out.println("Valid");
        } else {
            System.out.println("Invalid");
        }
	}

}
