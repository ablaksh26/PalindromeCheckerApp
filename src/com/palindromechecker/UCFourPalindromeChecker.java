package com.palindromechecker;

import java.util.*;

/*
 * 
 * @author: Abhilaksh
 * @version: 4.0
 * 
 * */

public class UCFourPalindromeChecker {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String str1;
		System.out.println("Enter the String to check: ");
		str1 = sc.nextLine();
		
		boolean check = true;
		
		char[] charArray = str1.toCharArray();
		int i = 0;
		int j = charArray.length-1;
		
		while(i<j) {
			if(charArray[i] != charArray[j]) {
				check = false;
				break;
			}
			
			i++;
			j--;
		}
		
		System.out.println("Given String: "+str1);
		
		if(check) {
			System.out.println("The given string is a palindrome.");
		}
		else {
			System.out.println("It is not a palindrome.");
		}

	}

}
