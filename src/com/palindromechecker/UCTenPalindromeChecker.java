package com.palindromechecker;
import java.util.*;

/*
 * 
 * @author: Abhilaksh
 * @version: 10.0
 * 
 * */

public class UCTenPalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String: ");
		String str = sc.nextLine();
		
		boolean isPalindrome = true;
		
		char[] arr;
		
		
		
		str = str.toLowerCase();
		
		StringBuilder stB = new StringBuilder();
		
		for (char c: str.toCharArray()) {
			if (c >= 'a' && c <= 'z') {
				stB.append(c);
			}
		}
		
		arr = stB.toString().toCharArray();
		
		int start = 0;
		int end = arr.length-1;
		
		while(!(start>=end)) {
			if(arr[start] != arr[end]) {
				isPalindrome = false;
				break;
			}
			++start;
			--end;
		}
		
		if(isPalindrome) {
			System.out.println("It is a palindrome.");
		}
		else {
			System.out.println("It is not a palindrome.");
		}
		
	}
}