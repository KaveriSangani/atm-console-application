package com.PracticeChatgpt;
import java.util.Scanner;
public class StringPalindrome {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String original=sc.nextLine();
		original=original.toLowerCase();
		String reverse=new StringBuilder(original).toString();
		System.out.println(reverse);
		
		if(original.equals(reverse)) {
			System.out.println("Is a palindrome");
		}
		else {
			System.out.println("Not a Palindrome");
		}
		sc.close();
	}

}
