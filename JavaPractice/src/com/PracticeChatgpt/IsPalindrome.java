package com.PracticeChatgpt;
import java.util.Scanner;
public class IsPalindrome {
	static void Palindrome(String s) {
		String Original=s;
		String reversed="";
		
		for(int i=Original.length()-1;i>=0;i--) {
			reversed+=Original.charAt(i);
		}
		System.out.println(reversed);
		if(s.equals(reversed)) {
			System.out.println("Is a palindrome");
		}
		else {
			System.out.println("is not a palindrome");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		Palindrome(str);
		sc.close();
	}
}
