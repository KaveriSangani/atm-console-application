package com.stringhandling;

public class ReverseString {
	static String reverseString(String str) {
		String r="";
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			r=c+r;
		}
		return r;
	}
	public static void main(String[] args) {
		String str="java  is simple";
		String rver=reverseString(str);
		System.out.println(rver);
		if(rver==str) {
			System.out.println("Is a Palindrome");
		}
		else {
			System.out.println("Is not a Palindrome");
		}
	}
}
