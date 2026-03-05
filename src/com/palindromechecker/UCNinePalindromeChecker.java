package com.palindromechecker;
import java.util.*;

/*
 * 
 * @author: Abhilaksh
 * @version: 9
 * 
 * */

public class UCNinePalindromeChecker {
	
	private static boolean check(char[] arr, int start, int end) {
		if(start>=end) {
			return true;
		}
		if (arr[start] != arr[end]) {
			return false;
		}
		else {
			check(arr,++start,--end);
			return true;
		}
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str1;
		int start;
		int end;
		
		boolean isPalindrome = true;
		
		System.out.println("Enter the input string: ");
		str1 = sc.next();
		
		start = 0;
		end = str1.length()-1;
		
		isPalindrome = check(str1.toCharArray(),start,end);
		
		if (isPalindrome) {
			System.out.println("The given string is a palindrome.");
		}
		else {
			System.out.println("The given string is not a palindrome.");
		}	
		
		
	}
}




