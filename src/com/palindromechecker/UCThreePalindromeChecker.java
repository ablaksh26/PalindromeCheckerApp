package com.palindromechecker;
import java.util.*;

/*
 * 
 * @author: Abhilaksh
 * @version: 3.0
 * 
 * */

public class UCThreePalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String value;
		
		System.out.println("Enter the String: ");
		value = sc.nextLine();
		
		String dummy = "";
		
		for (int j=value.length()-1; j>=0; j--) {
			dummy += value.charAt(j);
		}
		
		System.out.println("Original String: "+value);
		System.out.println("Reversed String: "+dummy);
		
		if(value.equals(dummy)) {
			System.out.println("It is a palindrome.");
		}
		else {
			System.out.println("It is not a palindrome.");
		}
		
	}
}
