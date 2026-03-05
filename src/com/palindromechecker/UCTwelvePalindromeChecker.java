package com.palindromechecker;

import java.util.*;

/*
* 
* @author: Abhilaksh
* @version: 12.0
* 
*/

public class UCTwelvePalindromeChecker {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the input String: ");
		String s = sc.nextLine();
		
		Service PS = new PalindromeService();
		
		if(PS.check(s)) System.out.println("The given string is a Palindrome.");
		else System.out.println("The string is not a Palindrome.");

	}

}

