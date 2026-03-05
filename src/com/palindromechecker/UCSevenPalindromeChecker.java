package com.palindromechecker;
import java.util.*;


/*
 * @author: Abhilaksh
 * @version: 6.0
 * */

public class UCSevenPalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str1;
		
		boolean isPalindrome = true;
		
		System.out.println("Enter the input string: ");
		str1 = sc.next();
		
		Deque<Character> deque = new ArrayDeque<>();
		
		for (char c: str1.toCharArray()) {
			deque.add(c);
		}
		
		while(deque.size() > 1) {
			if(deque.removeFirst() != deque.removeLast()) {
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



