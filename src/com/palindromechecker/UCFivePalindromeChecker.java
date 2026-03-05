package com.palindromechecker;
import java.util.*;

/*
 * @author: Abhilaksh
 * @version: 6.0
 * */

public class UCFivePalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str1;
		
		boolean isPalindrome = true;
		
		System.out.println("Enter the input string: ");
		str1 = sc.next();
		
		Queue<Character> queue = new LinkedList<>();
		
		Stack<Character> stack = new Stack<>();
		
		for(char c: str1.toCharArray()) {
			stack.push(c);
			queue.add(c);
		}
		
		while(!stack.isEmpty()) {
			if(stack.pop() != queue.remove()) {
				isPalindrome = false;
				break;
			}
		}
		
		if (isPalindrome) {
			System.out.println("The given string is a palindrome.");
		}
		else {
			System.out.println("The given string is not a palindrome.");
		}	
		
	}
	
}
