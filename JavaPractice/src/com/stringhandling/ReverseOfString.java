package com.stringhandling;

import java.util.Scanner;

public class ReverseOfString {
	static String reverseString(String str) { 
		String rs="";
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			rs=c+rs;
		}
		return rs;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		String str=sc.nextLine();
		String rstr=reverseString(str);
		System.out.println("reverse of string "+rstr);
		if(str.equalsIgnoreCase(rstr)) {
			System.out.println("The given string is palindrome! "+str);
		}
		else {
			System.out.println("The String is not a Palindrome "+str); 
			
		}
	}

}
