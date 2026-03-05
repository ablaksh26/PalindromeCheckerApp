package com.palindromechecker;
import java.util.*;
/*
 * 
 * @author: Abhilaksh
 * @version: 5.0
 * 
 * Stack Based Palindrome Checker
 * */

public class UCFivePalindromeChecker {
	public static void main(String[] args) {
		
		// Take the String as an input from the user.
		String str1;
		Scanner sc = new Scanner(System.in);
		boolean isPalindrome = true;
		
		System.out.println("Enter the Input String: ");
		str1 = sc.next();
		
		Stack<Character> stack = new Stack<>();
		
		for(char c: str1.toCharArray()) {
			stack.push(c);
		}
		
		for(char c: str1.toCharArray()) {
			if(c != stack.pop()) {
				isPalindrome = false;
				break;
			}
		}
		
		if(isPalindrome) {
			System.out.println("The Given String is a Palindrome.");
		}
		else {
			System.out.println("It is not a palindrome.");
		}
		
	}
}
