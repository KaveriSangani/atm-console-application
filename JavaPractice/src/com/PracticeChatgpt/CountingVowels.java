package com.PracticeChatgpt;
import java.util.Scanner;
public class CountingVowels {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();
		input=input.toLowerCase();
		System.out.println("Vowels in the String: ");
		for(int i=0;i<input.length();i++) {
			char ch=input.charAt(i);
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
				System.out.println(ch+" ");
			}
		}
		sc.close();
	}

}
