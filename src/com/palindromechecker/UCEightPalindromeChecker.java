package com.palindromechecker;
import java.util.*;

/*
 * @author: Abhilaksh
 * @version: 8.0
 * */


public class UCEightPalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str1;
		
		boolean isPalindrome = true;
		
		LinkedList<Character> linklist = new LinkedList<>();
		
		System.out.println("Enter the input string: ");
		str1 = sc.next();
		
		for(char c: str1.toCharArray()) {
			linklist.add(c);
		}
		
		while(linklist.size()>1) {
			if(linklist.removeFirst() != linklist.removeLast()) {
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












