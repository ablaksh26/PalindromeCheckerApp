package com.palindromechecker;


public class UCTwoPalindromeChecker {
	public static void main(String[] args) {
		
		String test = "abcba";
		boolean check = true;
		
		for (int i=0; i<test.length()/2; i++) {
			if(test.charAt(i) != test.charAt(test.length()-i-1)) {
				check = false;
			}
		}
		
		System.out.println("Given String: abcba");
		
		if (check == true) System.out.println("The Given String is a Palindrome.");
		else System.out.println("The Given String is not a palindrome.");
	}
}
