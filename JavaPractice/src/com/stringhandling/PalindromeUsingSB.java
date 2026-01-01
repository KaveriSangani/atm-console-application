package com.stringhandling;

import java.util.Scanner;

public class PalindromeUsingSB {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		StringBuilder sb1=new StringBuilder(str);
		StringBuilder sb=new StringBuilder(str);
		sb.reverse();
		if(sb1.toString().equals(sb.toString())) {
			System.out.println("isPalindrome");
		}
		else {
			System.out.println("not a palindrome");
		}
	}

}
