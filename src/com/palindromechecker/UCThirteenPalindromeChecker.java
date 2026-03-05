package com.palindromechecker;

import java.util.*;

/*
 * @author: Abhilaksh
 * @version: 13.0
 * 
 * 
 * */

public class UCThirteenPalindromeChecker {
	
	public static void checkPalindrome1(String str) {
		int start=0;
		int end=str.length()-1;
		boolean isPalindrome = true;
		while(start<=end) {
			if(str.charAt(start)!=str.charAt(end)) {
				isPalindrome = false;
				break;
			}
			start++;
			end--;
		}
		
		if(isPalindrome) {
			System.out.println("The given string is a Palindrome.");
		} 
		else {
			System.out.println("The given string is not a Palindrome.");
		} 
			
	}
	
	public static void checkPalindrome2(String str) {
		Stack<Character> stack = new Stack<>();
		boolean isPalindrome = true;
		for(char c : str.toCharArray()) {
			stack.push(c);
		}
		
		for(char c : str.toCharArray()) {
			if(c!=stack.pop()) {
				isPalindrome = false;
				break;
			}
		}
		
		if(isPalindrome) {
			System.out.println("The given string is a Palindrome.");
		}
		else {
			System.out.println("The given string is not a Palindrome.");
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter String: ");
		String str = sc.nextLine();
		
		long startTime1 = System.nanoTime();
		checkPalindrome1(str);
		long endTime1 = System.nanoTime();
		
		long startTime2 = System.nanoTime();
		checkPalindrome2(str);
		long endTime2 = System.nanoTime();
		
		System.out.println("Two Pointer Approach: " + (endTime1-startTime1) + "ns");
		System.out.println("Stack Approach: " + (endTime2-startTime2) + "ns");
		
	}

}