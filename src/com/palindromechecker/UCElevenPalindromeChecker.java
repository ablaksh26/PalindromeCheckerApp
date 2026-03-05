package com.palindromechecker;

public class UCElevenPalindromeChecker {
	public static void main(String[] args) {
		
		String input = "madam";
		boolean isPalindrome;
		
		isPalindrome = PalindromeService.checkPalindrome(input);
		
		if(isPalindrome) {
			System.out.println("The input string is a palindrome.");
		}
		else {
			System.out.println("Not a palindrome.");
		}
		
	}
}

class PalindromeService{
	public static boolean checkPalindrome(String input){
		int start = 0;
		int end = input.length() -1;
		boolean check = true;
		
		char[] arr = input.toCharArray();
			while (start<end) {
				if(arr[start] != arr[end]) {
					check = false;
				}
				start++;
				end--;
			}
		
		return check;
	}
}